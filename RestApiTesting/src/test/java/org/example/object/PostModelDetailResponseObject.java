package org.example.object;

import lombok.*;
import org.example.model.PostModel;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PostModelDetailResponseObject {
    private String contentType;
    private int statusCode;
    private List<PostModel> postModel;
    private String responseBody;
}
