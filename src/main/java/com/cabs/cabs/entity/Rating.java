package com.cabs.cabs.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Rating")
public class Rating {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "value")
    private Integer value;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "feedback")
    private String feedback;
    
    @Column(name = "cabinet_id")
    private Integer cabinetId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cabinet_id", insertable = false, updatable = false)
    private Cabinet cabinet;
    
    // Constructors
    public Rating() {}
    
    public Rating(Integer value, String status, String feedback, Integer cabinetId) {
        this.value = value;
        this.status = status;
        this.feedback = feedback;
        this.cabinetId = cabinetId;
    }
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    
    public Integer getCabinetId() { return cabinetId; }
    public void setCabinetId(Integer cabinetId) { this.cabinetId = cabinetId; }
    
    public Cabinet getCabinet() { return cabinet; }
    public void setCabinet(Cabinet cabinet) { this.cabinet = cabinet; }
}