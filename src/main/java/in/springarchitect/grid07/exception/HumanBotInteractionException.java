package in.springarchitect.grid07.exception;

public class HumanBotInteractionException extends RuntimeException {
    public HumanBotInteractionException() {
        super("human-bot communication cooldown");
    }
}
