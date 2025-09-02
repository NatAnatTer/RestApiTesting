package org.example.objects;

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
    private String uri;
    private int successStatus;
    private List<PostIdsDetail> postIdsDetail;
    private UserModel userModel;
}