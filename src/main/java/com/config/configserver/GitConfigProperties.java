package com.config.configserver;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.cloud.config.server.git")
public class GitConfigProperties {

    private String username;
    private String password;
    private String uri;

    public GitConfigProperties() {
        // Set defaults from environment variables or application properties
        this.username = System.getenv("GIT_USERNAME") != null ?
                       System.getenv("GIT_USERNAME") : "oauth2";
        this.password = System.getenv("GIT_PASSWORD") != null ?
                       System.getenv("GIT_PASSWORD") : "";
        this.uri = System.getenv("GIT_URI") != null ?
                  System.getenv("GIT_URI") : "https://github.com/codernobert/config-repo.git";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    @Override
    public String toString() {
        return "GitConfigProperties{" +
                "username='" + username + '\'' +
                ", password='" + (password != null && !password.isEmpty() ? "***" : "NOT_SET") + '\'' +
                ", uri='" + uri + '\'' +
                '}';
    }
}

