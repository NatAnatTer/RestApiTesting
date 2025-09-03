package org.example.objects;

import lombok.*;
import org.example.model.PostModel;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PostIdsDetail {
    private int id;
    private int statusCode;
    private PostModel postModel;
}
