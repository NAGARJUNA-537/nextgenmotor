package com.nextgenmotor.nextgenmotor.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nextgenmotor.nextgenmotor.model.MotorStatus;
import com.nextgenmotor.nextgenmotor.repository.MotorStatusRepository;

import java.time.Instant;

@Service
public class MotorServiceImpl implements MotorService {

    @Autowired
    private MotorStatusRepository repo; 

    @Override
    public MotorStatus getLatestStatus() {
        return repo.findTopByOrderByLastUpdatedTimeDesc();
    }

    @Override
    public MotorStatus updateStatus(boolean motorOn, int waterLevel, String location) {
        MotorStatus status = new MotorStatus();
        status.setMotorOn(motorOn);
        status.setWaterLevel(waterLevel);
        status.setLocation(location);
        status.setLastUpdatedTime(Instant.now().toEpochMilli());
        return repo.save(status);
    }
}
