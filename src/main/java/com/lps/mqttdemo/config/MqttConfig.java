package com.lps.mqttdemo.config;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MQTT 配置类
 * 用于配置 MQTT 客户端连接参数
 */
@Configuration
public class MqttConfig {

    @Value("${mqtt.broker-url}")
    private String brokerUrl;

    @Value("${mqtt.client-id}")
    private String clientId;

    @Value("${mqtt.connection-timeout}")
    private int connectionTimeout;

    @Value("${mqtt.keep-alive-interval}")
    private int keepAliveInterval;

    @Value("${mqtt.automatic-reconnect}")
    private boolean automaticReconnect;

    @Value("${mqtt.clean-session}")
    private boolean cleanSession;

    /**
     * 创建 MQTT 连接选项
     */
    @Bean
    public MqttConnectOptions mqttConnectOptions() {
        MqttConnectOptions options = new MqttConnectOptions();
        options.setServerURIs(new String[]{brokerUrl});
        options.setConnectionTimeout(connectionTimeout);
        options.setKeepAliveInterval(keepAliveInterval);
        options.setAutomaticReconnect(automaticReconnect);
        options.setCleanSession(cleanSession);
        return options;
    }

    /**
     * 创建 MQTT 客户端（用于发布消息）
     */
    @Bean
    public MqttClient mqttClient(MqttConnectOptions mqttConnectOptions) throws MqttException {
        MqttClient client = new MqttClient(brokerUrl, clientId + "-publisher");
        client.connect(mqttConnectOptions);
        return client;
    }

    /**
     * 创建订阅端 MQTT 客户端
     */
    @Bean(name = "subscriberMqttClient")
    public MqttClient subscriberMqttClient(MqttConnectOptions mqttConnectOptions) throws MqttException {
        MqttClient client = new MqttClient(brokerUrl, clientId + "-subscriber");
        client.connect(mqttConnectOptions);
        return client;
    }
}

