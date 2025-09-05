package org.example.object;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ApiResponse<T> {
    private int statusCode;
    private String contentType;
    private List<T> model;
    private String responseBody;
}
