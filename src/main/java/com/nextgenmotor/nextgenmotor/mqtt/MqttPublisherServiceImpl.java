package com.nextgenmotor.nextgenmotor.mqtt;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.stereotype.Service;

@Service
public class MqttPublisherServiceImpl implements MqttPublisherService {

    private static final String BROKER_URL = "tcp://broker.hivemq.com:1883";
   // private static final String BROKER_URL = "ssl://b31b744bae504481873ee84b371f6d97.s1.eu.hivemq.cloud:8883";
    private static final String TOPIC = "nextgen/motor/control";
    private static final String CLIENT_ID = "NextGenMotorPublisher";

    @Override 
    public void publishMotorControl(boolean motorOn) {
        try {
            MqttClient client = new MqttClient(BROKER_URL, CLIENT_ID, null);
            MqttConnectOptions options = new MqttConnectOptions();
            options.setCleanSession(true);

            // Add your HiveMQ Cloud credentials here
            options.setUserName("Naga2301");
            options.setPassword("Naga@2301".toCharArray());

            client.connect(options);

            String message = motorOn ? "ON" : "OFF";
            MqttMessage mqttMessage = new MqttMessage(message.getBytes());
            mqttMessage.setQos(1);

            client.publish(TOPIC, mqttMessage);
            System.out.println(" Published MQTT message: " + message);

            client.disconnect();
        } catch (Exception e) {
            System.err.println(" MQTT Publish Error: " + e.getMessage());
        }
    }
}



