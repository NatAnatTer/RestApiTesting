package org.example.object;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.model.UserModel;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConfigTestObject {
    private String url;
    private PostIdsDetail postIdsDetail;
    private int idNonExistPost;
    private int countOfCharTitle;
    private int countOfCharBody;
    private int userIdForNewPost;
    private UserModel userModel;
}