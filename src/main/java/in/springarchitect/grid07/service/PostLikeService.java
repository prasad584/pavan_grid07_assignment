package in.springarchitect.grid07.service;

import in.springarchitect.grid07.dto.PostLikeRequest;
import in.springarchitect.grid07.entity.Post;
import in.springarchitect.grid07.entity.PostLike;
import in.springarchitect.grid07.exception.PostNotFoundException;
import in.springarchitect.grid07.exception.UnableToLikePostException;
import in.springarchitect.grid07.repository.PostLikeRepository;
import in.springarchitect.grid07.repository.PostRepository;
import in.springarchitect.grid07.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostLikeService {
    private final PostLikeRepository postLikeRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final ViralityService viralityService;

    @Transactional
    public PostLike likePost(Long postId, @Valid PostLikeRequest postLikeRequest) {
        Post post = postRepository.findById(postId).orElseThrow(
                PostNotFoundException::new
        );
        if(!userRepository.existsById(postLikeRequest.getUserId()) || postLikeRepository.existsByUserIdAndPost_Id(postLikeRequest.getUserId(), postId)){
            throw new UnableToLikePostException("Error while liking post");
        }
        PostLike postLike = new PostLike();
        postLike.setPost(post);
        postLike.setUserId(postLikeRequest.getUserId());
        postLike.setCreatedAt(LocalDateTime.now());
        viralityService.incrementScore(postId, 20);
        postLikeRepository.save(postLike);
        return postLike;
    }
}

