package com.rajput.journalApp.service;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.sync.RedisCommands;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RedisConnectionTest {

    @Test
    void testRedisCloudConnection() {
        // Replace this with your Redis cloud URL (including password)
        // Format: redis://:<password>@<host>:<port>
        String redisUrl = "redis://default:Ta0Mwa49JUY59RCcWsupjt2ESk867hCE@redis-11879.c264.ap-south-1-1.ec2.redns.redis-cloud.com:11879";

        RedisClient client = RedisClient.create(redisUrl);
        var connection = client.connect();
        RedisCommands<String, String> commands = connection.sync();

        // Simple test
        String pong = commands.ping();
        System.out.println("PING Response: " + pong);  // Should print "PONG"

        // Optional: set and get
        commands.set("test_key", "hello");
        String value = commands.get("test_key");
        System.out.println("Value from Redis: " + value);

        connection.close();
        client.shutdown();
    }
}
