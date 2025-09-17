package com.amortutor.models;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.PropertyName;

public class Profile {
    private String id;
    private String name;
    private String type; // "DOG", "CAT", "PLANT", etc.
    private String avatarUrl;
    private String nextTask;
    private Timestamp nextReminder;

    // Empty constructor needed for Firestore
    public Profile() {}

    // Getters and setters
    @PropertyName("name")
    public String getName() {
        return name;
    }

    @PropertyName("name")
    public void setName(String name) {
        this.name = name;
    }

    @PropertyName("type")
    public String getType() {
        return type;
    }

    @PropertyName("type")
    public void setType(String type) {
        this.type = type;
    }

    @PropertyName("avatarUrl")
    public String getAvatarUrl() {
        return avatarUrl;
    }

    @PropertyName("avatarUrl")
    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    @PropertyName("nextTask")
    public String getNextTask() {
        return nextTask;
    }

    @PropertyName("nextTask")
    public void setNextTask(String nextTask) {
        this.nextTask = nextTask;
    }

    @PropertyName("nextReminder")
    public Timestamp getNextReminder() {
        return nextReminder;
    }

    @PropertyName("nextReminder")
    public void setNextReminder(Timestamp nextReminder) {
        this.nextReminder = nextReminder;
    }

    // ID is not stored in Firestore but used locally
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
