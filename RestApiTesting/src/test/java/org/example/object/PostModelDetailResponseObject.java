package org.example.object;

import io.restassured.http.ContentType;
import lombok.*;
import org.example.model.PostModel;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PostModelDetailResponseObject {
    private ContentType contentType;
    private int statusCode;
    private List<PostModel> postModel;
}
