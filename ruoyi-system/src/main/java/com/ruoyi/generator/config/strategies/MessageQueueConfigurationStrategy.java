package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 消息队列配置策略
 * 
 * @author ruoyi
 */
public class MessageQueueConfigurationStrategy extends BaseConfigurationStrategy {
    
    @Override
    public boolean supports(Dependency dependency) {
        String artifactId = dependency.getArtifactId();
        return "spring-boot-starter-amqp".equals(artifactId) || 
               "spring-kafka".equals(artifactId);
    }
    
    @Override
    public int getPriority() {
        return 40;
    }
    
    @Override
    protected void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request) {
        for (Dependency dependency : dependencies) {
            if ("spring-boot-starter-amqp".equals(dependency.getArtifactId())) {
                addRabbitMQConfig(configData);
            } else if ("spring-kafka".equals(dependency.getArtifactId())) {
                addKafkaConfig(configData);
            }
        }
    }
    
    private void addRabbitMQConfig(ConfigurationData configData) {
        Map<String, Object> rabbitmqConfig = new HashMap<>();
        
        rabbitmqConfig.put("host", "localhost");
        rabbitmqConfig.put("port", 5672);
        rabbitmqConfig.put("username", "guest");
        rabbitmqConfig.put("password", "guest");
        rabbitmqConfig.put("virtual-host", "/");
        
        // 连接配置
        rabbitmqConfig.put("connection-timeout", "15s");
        rabbitmqConfig.put("requested-heartbeat", "30s");
        
        // 生产者配置
        Map<String, Object> publisherConfig = new HashMap<>();
        publisherConfig.put("confirm-type", "correlated");
        publisherConfig.put("returns", true);
        rabbitmqConfig.put("publisher", publisherConfig);
        
        // 消费者配置
        Map<String, Object> listenerConfig = new HashMap<>();
        Map<String, Object> simpleConfig = new HashMap<>();
        simpleConfig.put("acknowledge-mode", "manual");
        simpleConfig.put("concurrency", 1);
        simpleConfig.put("max-concurrency", 5);
        simpleConfig.put("prefetch", 1);
        listenerConfig.put("simple", simpleConfig);
        rabbitmqConfig.put("listener", listenerConfig);
        
        configData.putSpringConfig("rabbitmq", rabbitmqConfig);
    }
    
    private void addKafkaConfig(ConfigurationData configData) {
        Map<String, Object> kafkaConfig = new HashMap<>();
        
        kafkaConfig.put("bootstrap-servers", "localhost:9092");
        
        // 生产者配置
        Map<String, Object> producerConfig = new HashMap<>();
        producerConfig.put("key-serializer", "org.apache.kafka.common.serialization.StringSerializer");
        producerConfig.put("value-serializer", "org.apache.kafka.common.serialization.StringSerializer");
        producerConfig.put("acks", "all");
        producerConfig.put("retries", 3);
        producerConfig.put("batch-size", 16384);
        producerConfig.put("linger-ms", 5);
        producerConfig.put("buffer-memory", 33554432);
        kafkaConfig.put("producer", producerConfig);
        
        // 消费者配置
        Map<String, Object> consumerConfig = new HashMap<>();
        consumerConfig.put("key-deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
        consumerConfig.put("value-deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
        consumerConfig.put("group-id", "default-group");
        consumerConfig.put("auto-offset-reset", "earliest");
        consumerConfig.put("enable-auto-commit", false);
        consumerConfig.put("session-timeout-ms", 30000);
        consumerConfig.put("heartbeat-interval-ms", 10000);
        kafkaConfig.put("consumer", consumerConfig);
        
        configData.putSpringConfig("kafka", kafkaConfig);
    }
}