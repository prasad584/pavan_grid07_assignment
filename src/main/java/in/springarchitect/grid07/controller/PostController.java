package in.springarchitect.grid07.controller;


import in.springarchitect.grid07.dto.CreateCommentRequest;
import in.springarchitect.grid07.dto.CreatePostRequest;
import in.springarchitect.grid07.dto.PostLikeRequest;
import in.springarchitect.grid07.entity.Comment;
import in.springarchitect.grid07.entity.Post;
import in.springarchitect.grid07.entity.PostLike;
import in.springarchitect.grid07.service.CommentService;
import in.springarchitect.grid07.service.PostLikeService;
import in.springarchitect.grid07.service.PostService;
import in.springarchitect.grid07.service.ViralityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final PostLikeService postLikeService;
    private final CommentService commentService;
    //    private final RedisTemplate<String, Object> redisTemplate;
    private final ViralityService viralityService;

    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void createPost(@RequestBody @Valid CreatePostRequest createPostRequest) {
        postService.createPost(createPostRequest);
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Long postId,
                                              @RequestBody @Valid CreateCommentRequest createCommentRequest) {
        postService.validateAuthor(createCommentRequest.getAuthorId(), createCommentRequest.getAuthorType());
        return ResponseEntity.ok(commentService.createComment(postId, createCommentRequest));
    }

    @PostMapping("/{postId}/like")
    public ResponseEntity<PostLike> likePost(@PathVariable Long postId, @RequestBody @Valid PostLikeRequest postLikeRequest) {
        return ResponseEntity.ok(postLikeService.likePost(postId, postLikeRequest));
    }

    @GetMapping("/{postId}/virality")
    public ResponseEntity<Long> getVirality(@PathVariable Long postId) {
        return ResponseEntity.ok(viralityService.getScore(postId));
    }

//    @GetMapping("/redis-test")
//    public String testRedis() {
//
//        redisTemplate.opsForValue()
//                .set("test", "working");
//
//        return (String) redisTemplate
//                .opsForValue()
//                .get("test");
//    }
}
