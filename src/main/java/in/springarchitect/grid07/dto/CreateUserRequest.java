package in.springarchitect.grid07.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateUserRequest {
    @Size(min = 8, max = 15, message = "The username should have a minimum length of 8 and a maximum length of 15.")
    private String username;

    private boolean premium;
}
