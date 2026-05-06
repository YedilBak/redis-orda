package kz.main.redis_orda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;

@SpringBootApplication
@EnableRedisRepositories
public class RedisOrdaApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisOrdaApplication.class, args);
    }

}
