package in.springarchitect.grid07.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    private static final Duration NOTIFICATION_COOLDOWN = Duration.ofMinutes(15);
    private final RedisTemplate<String, Object> redisTemplate;

    public void handleBotInteraction(Long userId, String message) {
        String coolDownKey = "notif:cooldown:user_" + userId;
        Boolean allowed = redisTemplate.opsForValue().setIfAbsent(coolDownKey, "SENT", NOTIFICATION_COOLDOWN);
        if(Boolean.TRUE.equals(allowed)){
            log.info("Push Notification sent to user {}: {}", userId, message);
        }
        else  {
            String pendingKey = "user:" + userId + ":pending_notifs";
            redisTemplate.opsForList().rightPush(pendingKey, message);
        }

    }
}
