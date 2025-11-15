/*package com.nextgenmotor.nextgenmotor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nextgenmotor.nextgenmotor.model.MotorStatus;
import com.nextgenmotor.nextgenmotor.mqtt.MqttPublisherService;
import com.nextgenmotor.nextgenmotor.service.MotorService;

@RestController
@RequestMapping("/api/motor")
@CrossOrigin(origins = "*")
public class MotorController {

    @Autowired
    private MqttPublisherService mqttPublisherService;

    @Autowired
    private MotorService service;

    //  Get latest motor status
    @GetMapping("/status")
    public MotorStatus getMotorStatus() {
        return service.getLatestStatus();
    }

    //  Update motor status manually
    @PostMapping("/update")
    public MotorStatus updateStatus(@RequestParam boolean motorOn,
                                    @RequestParam int waterLevel,
                                    @RequestParam String location) {
        return service.updateStatus(motorOn, waterLevel, location);
    }

    //  Control motor via MQTT and store in DB
    @PostMapping("/control")
    public MotorStatus controlMotor(@RequestParam boolean motorOn,
                                    @RequestParam(required = false, defaultValue = "Unknown") String location) {

        // 1️ Publish control signal via MQTT
        mqttPublisherService.publishMotorControl(motorOn);

        // 2️ Save this action in database
        int waterLevel = 0;
        MotorStatus savedStatus = service.updateStatus(motorOn, waterLevel, location);

        System.out.println(" Motor " + (motorOn ? "ON" : "OFF") +
                " command sent & saved to DB: " + savedStatus);

        // 3️ Return response
        return savedStatus;
    }
}*/

package com.nextgenmotor.nextgenmotor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nextgenmotor.nextgenmotor.model.MotorStatus;
import com.nextgenmotor.nextgenmotor.mqtt.MqttPublisherService;
import com.nextgenmotor.nextgenmotor.service.MotorService;

@RestController
@RequestMapping("/api/motor")
@CrossOrigin(origins = "*")
public class MotorController {

    @Autowired
    private MqttPublisherService mqttPublisherService;

    @Autowired
    private MotorService service;

    //  Get latest motor status (supports JSON & XML)
    @GetMapping(value = "/status", produces = {"application/json", "application/xml"})
    public MotorStatus getMotorStatus() {
        return service.getLatestStatus();
    }

    //  Update motor status manually (supports JSON & XML)
    @PostMapping(value = "/update", produces = {"application/json", "application/xml"})
    public MotorStatus updateStatus(@RequestParam boolean motorOn,
                                    @RequestParam int waterLevel,
                                    @RequestParam String location) {
        return service.updateStatus(motorOn, waterLevel, location);
    }

    //  Control motor via MQTT and store data in DB (supports JSON & XML)
    @PostMapping(value = "/control", produces = {"application/json", "application/xml"})
    public MotorStatus controlMotor(@RequestParam boolean motorOn,
                                    @RequestParam(required = false, defaultValue = "default-location") String location) {

        // 1️ Publish MQTT ON/OFF signal
        mqttPublisherService.publishMotorControl(motorOn);

        // 2️ Save this action in the database
        int waterLevel = 0; // default water level when toggling motor
        MotorStatus savedStatus = service.updateStatus(motorOn, waterLevel, location);

        System.out.println(" Motor " + (motorOn ? "ON" : "OFF") + 
                           " command sent & saved to DB: " + savedStatus);

        // 3️ Return response
        return savedStatus;
    }
}

