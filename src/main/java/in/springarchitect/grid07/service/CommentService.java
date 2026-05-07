package in.springarchitect.grid07.service;

import in.springarchitect.grid07.dto.CreateCommentRequest;
import in.springarchitect.grid07.entity.AuthorType;
import in.springarchitect.grid07.entity.Comment;
import in.springarchitect.grid07.entity.Post;
import in.springarchitect.grid07.exception.CommentNotFoundException;
import in.springarchitect.grid07.exception.PostNotFoundException;
import in.springarchitect.grid07.repository.CommentRepository;
import in.springarchitect.grid07.repository.PostRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final ViralityService viralityService;
    private final GuardrailsService guardrailsService;
    private final NotificationService notificationService;

    @Transactional
    public Comment createComment(Long postId, @Valid CreateCommentRequest createCommentRequest) {
        Post post = postRepository.findById(postId).orElseThrow(
                PostNotFoundException::new
        );

        int depth = 1;
        Comment parentComment = null;

        if(createCommentRequest.getParentCommentId() != null) {
            parentComment = commentRepository.findById(createCommentRequest.getParentCommentId()).orElseThrow(
                    CommentNotFoundException::new
            );
            if(!parentComment.getPost().getId().equals(post.getId())) {
                throw new RuntimeException("Post comment communication");
            }
            depth = parentComment.getDepthLevel() + 1;
            if(depth > 20) {
                throw new RuntimeException("Depth level out of bounds");
            }
        }
        if(createCommentRequest.getAuthorType().equals(AuthorType.USER)) {
            viralityService.incrementScore(postId, 50);
        }
        if(createCommentRequest.getAuthorType().equals(AuthorType.BOT)) {
            guardrailsService.checkHorizontalCap(postId);
            if(parentComment == null) {
                guardrailsService.coolDown(createCommentRequest.getAuthorId(), post.getAuthorId());
            }
            else if (parentComment.getAuthorType().equals(AuthorType.USER)) {
                guardrailsService.coolDown(createCommentRequest.getAuthorId(), parentComment.getAuthorId());
            }
            viralityService.incrementScore(postId, 1);
            notificationService.handleBotInteraction(
                    post.getAuthorId(),
                    "Bot replied to your post"
            );
        }
        Comment comment = new Comment();
        BeanUtils.copyProperties(createCommentRequest, comment);
        comment.setDepthLevel(depth);
        comment.setPost(post);
        comment.setParentComment(parentComment);
        comment.setCreatedAt(LocalDateTime.now());
        commentRepository.save(comment);
        return comment;
    }
}

