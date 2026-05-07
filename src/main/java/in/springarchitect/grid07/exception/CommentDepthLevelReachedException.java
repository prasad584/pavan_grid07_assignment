package in.springarchitect.grid07.exception;

public class CommentDepthLevelReachedException extends RuntimeException {
    public CommentDepthLevelReachedException(Long postId) {
        super("Comment Depth Level Reached for postId: " + postId);
    }
}
