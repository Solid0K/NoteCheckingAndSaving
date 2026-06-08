package com.krishu.notetaking.Model;

import jakarta.persistence.*;
import org.hibernate.annotations.CollectionIdJdbcTypeCode;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    @Lob
    private String markDownContent;
    @CreationTimestamp
    private LocalDateTime created_At;

    public Note(){}

    public Note(Integer id, String title, String markDownContent, LocalDateTime created_At) {
        this.id = id;
        this.title = title;
        this.markDownContent = markDownContent;
        this.created_At = created_At;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMarkDownContent() {
        return markDownContent;
    }

    public void setMarkDownContent(String markDownContent) {
        this.markDownContent = markDownContent;
    }

    public LocalDateTime getCreated_At() {
        return created_At;
    }

    public void setCreated_At(LocalDateTime created_At) {
        this.created_At = created_At;
    }
}
