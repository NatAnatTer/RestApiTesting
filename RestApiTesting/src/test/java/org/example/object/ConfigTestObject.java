package org.example.object;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.model.UserModel;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConfigTestObject {
    private String url;
    private List<PostIdsDetail> postIdsDetail;
    private UserModel userModel;
}