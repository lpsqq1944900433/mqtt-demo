package com.lps.mqttdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MQTT Demo 主启动类
 * 
 * 功能说明：
 * 1. 启动时自动订阅配置的 MQTT 主题
 * 2. 提供 REST 接口 /publish 用于发布消息
 * 3. 接收到的消息会在控制台打印
 * 
 * 使用示例：
 * 1. 启动应用：运行 main 方法或使用 mvn spring-boot:run
 * 2. 发布消息：curl -X POST "http://localhost:8080/publish?message=Hello MQTT"
 * 3. 查看控制台：应用会自动接收并打印消息
 */
@SpringBootApplication
public class MqttDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(MqttDemoApplication.class, args);
    }

}
