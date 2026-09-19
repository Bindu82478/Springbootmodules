package com.redis.config;

import java.time.Duration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.connection.RedisConnectionFactory;

@Configuration
public class RedisConfig {
	@Bean
	public  RedisCacheConfiguration cacheConfiguration() {
		return RedisCacheConfiguration.defaultCacheConfig()
				
				.entryTtl(Duration.ofMinutes(10));
	}
	@Bean
	CommandLineRunner testRedisConnection(RedisConnectionFactory factory){
		return args ->{
			System.out.println("Redis connectred:"+ factory.getConnection().ping());
		};
	
	}


}