package org.example.object;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ApiResponse<T> {
    private String contentType;
    private int statusCode;
    private List<T> model;
    private String responseBody;
}
