package org.lldpractice.services;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService implements ICacheService {

    private final StringRedisTemplate redisTemplate;

    public RedisService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value.toString(), 2, TimeUnit.MINUTES);
    }

    @Override
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    @Override
    public void getAllKeysAndValues() {
        redisTemplate.keys("*").forEach(key -> {
            System.out.println("Key: " + key + " Value: " + redisTemplate.opsForValue().get(key));
        });
    }

    @Override
    public void deleteAll() {
        redisTemplate.delete(redisTemplate.keys("*"));
    }
}
