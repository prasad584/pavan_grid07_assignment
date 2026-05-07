package in.springarchitect.grid07.exception;

public class BotReplyLimitReachedException extends RuntimeException {
    public BotReplyLimitReachedException(Long postId) {
        super("Bot reply limit reached for the post " + postId);
    }
}
