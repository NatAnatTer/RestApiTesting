package org.example.model;

import lombok.*;

import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PostModel {
    private Integer userId;
    private Integer id;
    private String title;
    private String body;

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        PostModel post = (PostModel) obj;
        return Objects.equals(this.userId, post.userId)
                && Objects.equals(this.title, post.title) && Objects.equals(this.body, post.body) && (this.id == null || post.id == null || this.id.equals(post.id));
    }
//    (this.id == null || post.id == null ? true : this.id.equals(post.id)

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((userId == null) ? 0 : userId.hashCode());
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((title == null) ? 0 : title.hashCode());
        result = prime * result + ((body == null) ? 0 : body.hashCode());
        return result;
    }
}
