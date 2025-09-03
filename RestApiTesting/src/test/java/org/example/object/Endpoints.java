package org.example.object;

public enum Endpoints {
    POSTS_ENDPOINTS("/posts"),
    USERS_ENDPOINTS("/users");
    private final String description;

    Endpoints(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
