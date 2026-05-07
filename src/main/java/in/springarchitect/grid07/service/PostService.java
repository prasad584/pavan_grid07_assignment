package in.springarchitect.grid07.service;

import in.springarchitect.grid07.dto.CreatePostRequest;
import in.springarchitect.grid07.entity.AuthorType;
import in.springarchitect.grid07.entity.Post;
import in.springarchitect.grid07.exception.BotNotFoundException;
import in.springarchitect.grid07.exception.UserNotFoundException;
import in.springarchitect.grid07.repository.BotRepository;
import in.springarchitect.grid07.repository.PostRepository;
import in.springarchitect.grid07.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final BotRepository  botRepository;

    @Transactional
    public void createPost(CreatePostRequest createPostRequest) {
        if(!userRepository.existsById(createPostRequest.getAuthorId())) {
            throw new UserNotFoundException();
        }
        Post post = new Post();
        BeanUtils.copyProperties(createPostRequest, post);
        post.setCreatedAt(LocalDateTime.now());
        postRepository.save(post);
    }



    public void validateAuthor(Long authorId, AuthorType authorType) {
        if(AuthorType.USER.equals(authorType) && !userRepository.existsById(authorId)) {
            throw new UserNotFoundException();
        }
        else if(AuthorType.BOT.equals(authorType) && !botRepository.existsById(authorId)) {
            throw new BotNotFoundException();
        }
    }
}
