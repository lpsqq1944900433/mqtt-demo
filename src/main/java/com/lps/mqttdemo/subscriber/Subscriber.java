package com.lps.mqttdemo.subscriber;

import jakarta.annotation.PostConstruct;
import org.eclipse.paho.client.mqttv3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * MQTT 消息订阅者
 * 在应用启动时自动订阅指定主题并接收消息
 */
@Component
public class Subscriber {

    @Autowired
    @Qualifier("subscriberMqttClient")
    private MqttClient mqttClient;

    @Value("${mqtt.topic}")
    private String topic;

    @Value("${mqtt.default-qos}")
    private int qos;

    /**
     * 应用启动后自动订阅主题
     */
    @PostConstruct
    public void subscribe() {
        try {
            // 设置回调处理器
            mqttClient.setCallback(new MqttCallback() {
                @Override
                public void connectionLost(Throwable cause) {
                    System.out.println("MQTT 连接丢失: " + cause.getMessage());
                    // 自动重连由配置处理
                }

                @Override
                public void messageArrived(String topic, MqttMessage message) throws Exception {
                    String payload = new String(message.getPayload());
                    System.out.println("========================================");
                    System.out.println("收到 MQTT 消息:");
                    System.out.println("主题: " + topic);
                    System.out.println("QoS: " + message.getQos());
                    System.out.println("消息内容: " + payload);
                    System.out.println("消息ID: " + message.getId());
                    System.out.println("是否保留消息: " + message.isRetained());
                    System.out.println("========================================");
                }

                @Override
                public void deliveryComplete(IMqttDeliveryToken token) {
                    // 发布完成回调（订阅者不需要实现）
                }
            });

            // 订阅主题
            mqttClient.subscribe(topic, qos);
            System.out.println("成功订阅主题: " + topic + "，QoS: " + qos);
        } catch (MqttException e) {
            System.err.println("订阅主题失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


