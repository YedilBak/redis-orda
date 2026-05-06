package kz.main.redis_orda.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@RedisHash(value = "users", timeToLive = 60)
public class User {
    @Id
    private String id;

    private String fullName;
    private double gpa;
    private String city;
}
