package in.springarchitect.grid07.dto;

import in.springarchitect.grid07.entity.AuthorType;
import lombok.Data;

@Data
public class CreateCommentRequest {

    private Long authorId;

    private AuthorType authorType;

    private String content;

    private Long parentCommentId;
}
