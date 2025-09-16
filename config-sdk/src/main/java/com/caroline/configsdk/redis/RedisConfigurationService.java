package com.caroline.configsdk.redis;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class RedisConfigurationService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisConfigurationService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void saveCreated(String key, Object value) {
        redisTemplate.opsForValue().set(key, value, 24, TimeUnit.HOURS);
    }

    public void saveUpdated(String key, Object value) {
        redisTemplate.opsForValue().set(key, value, 24, TimeUnit.HOURS);
    }

    public void delete(String key) {
        redisTemplate.delete(key);
    }

    public Optional<Object> find(String key) {
        return Optional.ofNullable(redisTemplate.opsForValue().get(key));
    }

    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
}
