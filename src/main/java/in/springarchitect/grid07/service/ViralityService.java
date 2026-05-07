package in.springarchitect.grid07.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViralityService {

    private final RedisTemplate<String, Object> redisTemplate;

    public void incrementScore(Long postId, int points) {
        String key = "post:" + postId + ":virality_score";
        redisTemplate.opsForValue().increment(key, points);
    }

    public Long getScore(Long postId) {
        String key = "post:" + postId + ":virality_score";
        return (Long) redisTemplate.opsForValue().get(key);
    }
}
