package com.rajput.journalApp.Service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajput.journalApp.api.response.WeatherResponse;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RedisService {

    @Autowired
    private RedisTemplate redisTemplate;

    public <T> T get(String key, Class<T> entityClass) {
        try {
            String json = (String) redisTemplate.opsForValue().get(key);
            log.info("Redis GET for key [{}]: {}", key, json);  // Add this
            if (json == null) return null;
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, entityClass);
        } catch (Exception e) {
            log.error("Exception while getting from Redis: " + e);
            return null;
        }
    }

    public void set(String key, Object o, Long ttl) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonValue = objectMapper.writeValueAsString(o);
            log.info("Redis SET key [{}] with value [{}]", key, jsonValue);  // Add this
            redisTemplate.opsForValue().set(key, jsonValue, ttl, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error("Exception while setting to Redis: " + e);
        }
    }

}
