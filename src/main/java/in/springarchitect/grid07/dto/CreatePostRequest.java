package in.springarchitect.grid07.dto;

import lombok.Data;

@Data
public class CreatePostRequest {

    private Long authorId;

    private String content;
}
