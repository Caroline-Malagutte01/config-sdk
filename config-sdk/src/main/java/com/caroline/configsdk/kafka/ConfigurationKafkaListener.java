package com.caroline.configsdk.kafka;

import com.caroline.configsdk.dto.ConfigEventDTO;
import com.caroline.configsdk.dto.ConfigurationActionENUM;
import com.caroline.configsdk.redis.RedisConfigurationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConfigurationKafkaListener {

    private final RedisConfigurationService redisService;

    public ConfigurationKafkaListener(RedisConfigurationService redisService) {
        this.redisService = redisService;
    }

    @KafkaListener(topics = "config-updates", groupId = "config-sdk-group")
    public void listen(ConfigEventDTO event) {
        String redisKey = event.namespace() + ":" + event.environment() + ":" + event.key();
        ConfigurationActionENUM action = event.getActionEnum();

        switch (action) {
            case CREATED -> redisService.saveCreated(redisKey, event.value());
            case UPDATED -> redisService.saveUpdated(redisKey, event.value());
            case DELETED -> redisService.delete(redisKey);
        }
    }
}
