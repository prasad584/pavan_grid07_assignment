package in.springarchitect.grid07.exception;

public class UnableToLikePostException extends RuntimeException {
    public UnableToLikePostException(String errorWhileLikingPost) {
        super(errorWhileLikingPost);
    }
}
