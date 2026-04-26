package main.java.edu.uptc.swii.cqrsquery.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

@Document(collection = "login")
public class Login {

    @Id
    @JsonProperty("document")
    private String document;

    @JsonProperty("username")
    private String username;

    @JsonProperty("password")
    private String password;

    public Login() {
    }

    public Login(String document, String username, String password) {
        this.document = document;
        this.username = username;
        this.password = password;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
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

    @Override
    public String toString() {
        return "Login [document=" + document + ", username=" + username + ", password=" + password + "]";
    }
}