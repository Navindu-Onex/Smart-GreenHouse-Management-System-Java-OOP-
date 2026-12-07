package com.smartplant.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Alert implements java.io.Serializable {
    private String id;
    private String source;
    private String description;
    private String severity;
    private String status;
    private LocalDateTime createdAt;

    public Alert(String id, String source, String description, String severity) {
        this.id = id;
        this.source = source;
        this.description = description;
        this.severity = severity;
        this.status = "Active";
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getSource() { return source; }
    public String getDescription() { return description; }
    public String getSeverity() { return severity; }
    public String getStatus() { return status; }
    public String getTime() {
        return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public void setSeverity(String severity) { this.severity = severity; }
    public void setStatus(String status) { this.status = status; }
}
