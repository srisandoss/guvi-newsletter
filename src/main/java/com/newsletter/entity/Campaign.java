package com.newsletter.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import com.newsletter.entity.Status;

@Document(collection = "campaigns")
public class Campaign {

    @Id
    private String id;

    private String name;
    private String subject;
    private String content;

    private String mailingListId;

    private Status status;

    private LocalDateTime scheduledTime;

    public Campaign() {}

    public Campaign(String id, String name, String subject, String content,
                    String mailingListId, Status status, LocalDateTime scheduledTime) {
        this.id = id;
        this.name = name;
        this.subject = subject;
        this.content = content;
        this.mailingListId = mailingListId;
        this.status = status;
        this.scheduledTime = scheduledTime;
    }

    // Getters & Setters

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getMailingListId() { return mailingListId; }
    public void setMailingListId(String mailingListId) { this.mailingListId = mailingListId; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }
}