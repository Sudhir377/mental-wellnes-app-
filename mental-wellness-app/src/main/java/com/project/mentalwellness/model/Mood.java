package com.project.mentalwellness.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Mood {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mood;
    private String note;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}