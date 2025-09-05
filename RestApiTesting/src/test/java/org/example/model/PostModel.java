package org.example.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PostModel {
    private Integer userId;
    private Integer id;
    private String title;
    private String body;
}
