package in.springarchitect.grid07.exception;

public class BotNotFoundException extends RuntimeException{
    public BotNotFoundException() {
        super("Bot not found");
    }
}
