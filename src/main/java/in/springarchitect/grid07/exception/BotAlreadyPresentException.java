package in.springarchitect.grid07.exception;

public class BotAlreadyPresentException extends RuntimeException {
    public BotAlreadyPresentException() {
        super("Bot Already exists in database");
    }
}
