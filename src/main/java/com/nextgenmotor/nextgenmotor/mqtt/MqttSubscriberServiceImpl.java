 package com.nextgenmotor.nextgenmotor.mqtt;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nextgenmotor.nextgenmotor.model.MotorStatus;
import com.nextgenmotor.nextgenmotor.repository.MotorStatusRepository;

import jakarta.annotation.PostConstruct;

@Service
public class MqttSubscriberServiceImpl implements MqttSubscriberService {

    @Autowired
    private MotorStatusRepository repository;

    private static final String BROKER_URL = "tcp://broker.hivemq.com:1883";
   // private static final String BROKER_URL = "ssl://b31b744bae504481873ee84b371f6d97.s1.eu.hivemq.cloud:8883";
    private static final String TOPIC = "nextgen/motor/data";
    private static final String CLIENT_ID = "NextGenMotorBackend";

    private final ObjectMapper objectMapper = new ObjectMapper(); 

    @Override
    @PostConstruct 
    public void subscribeToMotorData() {
        try {
            MqttClient client = new MqttClient(BROKER_URL, CLIENT_ID, null);
            MqttConnectOptions options = new MqttConnectOptions();
            options.setCleanSession(true);

            // Add your HiveMQ Cloud credentials here too    
            options.setUserName("Naga2301");
            options.setPassword("Naga@2301".toCharArray());

            client.connect(options);
            System.out.println("Connected to MQTT Broker: " + BROKER_URL);

            client.subscribe(TOPIC, (topic, message) -> {
                String payload = new String(message.getPayload());
                System.out.println(" Received MQTT message: " + payload);

                try {
                    MotorStatus status = objectMapper.readValue(payload, MotorStatus.class);
                    repository.save(status);
                    System.out.println(" Saved to DB: " + status);
                } catch (Exception e) {
                    System.err.println(" Error saving MQTT data: " + e.getMessage());
                }
            });

            System.out.println(" Subscribed to topic: " + TOPIC);

        } catch (Exception e) {
            System.err.println(" MQTT Connection Error: " + e.getMessage());
        }
    }
}



