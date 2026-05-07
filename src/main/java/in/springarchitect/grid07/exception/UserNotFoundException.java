package in.springarchitect.grid07.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException() {
        super("User Not found");
    }
}
