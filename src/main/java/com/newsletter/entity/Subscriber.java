package com.newsletter.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "subscribers")
public class Subscriber {

    @Id
    private String id;

    private String name;
    private String email;
    private String mailingListId;

    public Subscriber() {}

    public Subscriber(String id, String name, String email, String mailingListId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mailingListId = mailingListId;
    }

    public Subscriber(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMailingListId() {
        return mailingListId;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMailingListId(String mailingListId) {
        this.mailingListId = mailingListId;
    }
}