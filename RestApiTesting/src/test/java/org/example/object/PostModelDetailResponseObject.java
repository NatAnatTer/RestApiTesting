package org.example.object;

import lombok.*;
import org.example.model.PostModel;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PostModelDetailResponseObject {
    private String contentType;
    private int statusCode;
    private PostModel postModel;
    private String responseBody;
}
