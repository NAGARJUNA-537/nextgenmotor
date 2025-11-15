package com.nextgenmotor.nextgenmotor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "motor_status")     
public class MotorStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean motorOn;
    private int waterLevel;
    private String location;
    private long lastUpdatedTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public boolean isMotorOn() { return motorOn; }
    public void setMotorOn(boolean motorOn) { this.motorOn = motorOn; }

    public int getWaterLevel() { return waterLevel; }
    public void setWaterLevel(int waterLevel) { this.waterLevel = waterLevel; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public long getLastUpdatedTime() { return lastUpdatedTime; }
    public void setLastUpdatedTime(long lastUpdatedTime) { this.lastUpdatedTime = lastUpdatedTime; 
    }
	
}
