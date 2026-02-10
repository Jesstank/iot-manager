package com.example.iotmanager;

import org.springframework.beans.factory.annotation.Autowired; // 新增
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.messaging.MessageChannel;
import java.time.LocalDateTime; // 新增

@Configuration
public class MqttMessageHandler {

    @Autowired
    private SensorDataRepository repository; // 【新增】呼叫管理员

    @Bean
    public MessageChannel mqttInputChannel() {
        return new DirectChannel();
    }

    @Bean
    public MqttPahoMessageDrivenChannelAdapter inbound(MqttPahoClientFactory factory) {
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter("java_client_inbound_final_v4",
                        factory, "home/sensor/data");

        adapter.setCompletionTimeout(5000);
        adapter.setConverter(new org.springframework.integration.mqtt.support.DefaultPahoMessageConverter());
        adapter.setQos(1);
        adapter.setOutputChannel(mqttInputChannel());
        return adapter;
    }

    // 这里就是你已经跑通的逻辑，我们只加一行 save 动作
    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void handleMessage(org.springframework.messaging.Message<?> message) {
        // 1. 获取内容
        String payload = message.getPayload().toString();
        String topic = message.getHeaders().get("mqtt_receivedTopic").toString();

        // 2. 封装数据对象
        SensorData data = new SensorData();
        data.setPayload(payload);
        data.setTopic(topic);
        data.setReceiveTime(LocalDateTime.now());

        // 3. 执行存入数据库
        repository.save(data);

        System.out.println("\n\n**************************************");
        System.out.println("【数据库已同步】内容：" + payload);
        System.out.println("**************************************\n\n");
    }
}