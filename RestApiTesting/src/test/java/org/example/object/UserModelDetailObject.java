package org.example.object;

import lombok.*;
import org.example.model.UserModel;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class UserModelDetailObject {
    private int statusCode;
    private String contentType;
    private List<UserModel> userModels;
}
