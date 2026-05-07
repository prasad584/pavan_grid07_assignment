package in.springarchitect.grid07.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationScheduler {

    private final RedisTemplate<String, Object> redisTemplate;

    @Scheduled(fixedRate = 300000)
    public void sweepNotifications() {

        Set<String> keys = redisTemplate.keys("user:*:pending_notifs");
        if(keys == null || keys.isEmpty()) {
            return;
        }
        for(String key : keys) {
            Long size = redisTemplate.opsForList().size(key);
            if(size == null || size == 0) {
                continue;
            }
            List<Object> messages = redisTemplate.opsForList().range(key, 0, -1);
            log.info("Summarized Push Notification: {} bot interactions", size);
            redisTemplate.delete(key);
        }
    }
}