package com.lps.mqttdemo.publisher;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;

/**
 * MQTT 消息发布者
 * 提供 REST 接口用于发布 MQTT 消息
 */
@RestController
@RequestMapping("/publish")
public class Publisher {

    @Autowired
    private MqttClient mqttClient;

    @Value("${mqtt.topic}")
    private String defaultTopic;

    @Value("${mqtt.default-qos}")
    private int defaultQos;

    /**
     * 发布消息到默认主题
     *
     * @param message 要发布的消息内容
     * @return 发布结果
     */
    @PostMapping
    public ResponseEntity<String> publishMessage(@RequestParam String message) {
        return publishMessage(defaultTopic, message, defaultQos);
    }

    /**
     * 发布消息到指定主题
     *
     * @param topic   主题名称
     * @param message 消息内容
     * @param qos     QoS 等级（0, 1, 2）
     * @return 发布结果
     */
    @PostMapping("/{topic}")
    public ResponseEntity<String> publishToTopic(
            @PathVariable String topic,
            @RequestParam String message,
            @RequestParam(required = false, defaultValue = "1") int qos) {
        return publishMessage(topic, message, qos);
    }

    /**
     * 发布消息的核心方法
     *
     * @param topic   主题
     * @param message 消息内容
     * @param qos     QoS 等级
     * @return 发布结果
     */
    private ResponseEntity<String> publishMessage(String topic, String message, int qos) {
        try {
            // 确保客户端已连接
            if (!mqttClient.isConnected()) {
                mqttClient.reconnect();
            }

            // 创建 MQTT 消息
            MqttMessage mqttMessage = new MqttMessage(message.getBytes(StandardCharsets.UTF_8));
            mqttMessage.setQos(qos);
            mqttMessage.setRetained(false);

            // 发布消息
            mqttClient.publish(topic, mqttMessage);

            return ResponseEntity.ok(String.format("消息已成功发布到主题 [%s]，QoS: %d，内容: %s", topic, qos, message));
        } catch (MqttException e) {
            return ResponseEntity.status(500)
                    .body("发布消息失败: " + e.getMessage());
        }
    }
}


