package com.example.iotmanager;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

@Configuration
public class MqttMessageHandler {

    // 1. 定义这个“篮子”（Channel），名字必须叫 mqttInputChannel
    @Bean
    public MessageChannel mqttInputChannel() {
        return new DirectChannel();
    }

    // 2. 监听器：负责把消息捡起来放进篮子
    @Bean
    public MqttPahoMessageDrivenChannelAdapter inbound(MqttPahoClientFactory factory) {
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter("java_client_inbound_final_v4",
                        factory, "home/sensor/data");

        adapter.setCompletionTimeout(5000);
        adapter.setConverter(new org.springframework.integration.mqtt.support.DefaultPahoMessageConverter());
        adapter.setQos(1);
        // 重点：告诉它输出到上面定义的那个名为 mqttInputChannel 的 Bean
        adapter.setOutputChannel(mqttInputChannel());
        return adapter;
    }

    // 3. 处理逻辑：守在篮子旁边，一看到有东西进来就打印
    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void handleMessage(org.springframework.messaging.Message<?> message) {
        System.out.println("\n\n**************************************");
        System.out.println("【大功告成】后端终于抓到数据了！内容：");
        System.out.println(message.getPayload());
        System.out.println("**************************************\n\n");
    }
}