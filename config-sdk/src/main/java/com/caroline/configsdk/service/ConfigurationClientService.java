package com.caroline.configsdk.service;

import com.caroline.configsdk.dto.ConfigEventDTO;
import com.caroline.configsdk.dto.ConfigurationActionENUM;
import com.caroline.configsdk.redis.RedisConfigurationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfigurationClientService {

    private final RedisConfigurationService redisService;

    /** Aplica evento do Kafka no Redis */
    public void applyEvent(ConfigEventDTO event) {
        String namespace = event.namespace();
        String environment = event.environment();
        String key = event.key();
        String value = event.value();
        String redisKey = namespace + ":" + environment + ":" + key;

        ConfigurationActionENUM action = event.getActionEnum();

        switch (action) {
            case CREATED -> redisService.saveCreated(redisKey, value);
            case UPDATED -> redisService.saveUpdated(redisKey, value);
            case DELETED -> redisService.delete(redisKey);
            default -> throw new IllegalStateException("Ação desconhecida: " + action);
        }
    }
}
