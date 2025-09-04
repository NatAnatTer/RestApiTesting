package org.example.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PostModel {
    private int userId;
    private int id;
    private String title;
    private String body;

}
