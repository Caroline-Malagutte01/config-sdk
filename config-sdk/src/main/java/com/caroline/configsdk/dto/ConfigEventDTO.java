package com.caroline.configsdk.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConfigEventDTO(
        UUID id,
        String namespace,
        String environment,
        String key,
        String value,
        String action, // String vindo da service
        LocalDateTime timestamp
) {
    public ConfigurationActionENUM getActionEnum() {
        return ConfigurationActionENUM.valueOf(action.toUpperCase());
    }
}
