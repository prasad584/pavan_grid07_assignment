package in.springarchitect.grid07.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateBotRequest {

    @Size(min = 3, max = 42, message = "As per company standards, the name should not exceed a length of 42.")
    private String name;

    private String personaDescription;
}
