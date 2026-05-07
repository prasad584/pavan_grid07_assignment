package in.springarchitect.grid07.service;

import in.springarchitect.grid07.exception.BotReplyLimitReachedException;
import in.springarchitect.grid07.exception.CommentDepthLevelReachedException;
import in.springarchitect.grid07.exception.HumanBotInteractionException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class GuardrailsService {
    private final RedisTemplate<String, Object> redisTemplate;

    private static final int MAX_BOT_REPLIES = 100;
    private static final int COMMENT_DEPTH_LEVEL = 20;
    private static final Duration COOLDOWN_DURATION = Duration.ofMinutes(10);

    public void checkHorizontalCap(Long postId) {
        String key = "post:" + postId + ":bot_count";

        Long count = redisTemplate.opsForValue().increment(key);
        if(count > MAX_BOT_REPLIES) {
            redisTemplate.opsForValue().decrement(key);
            throw new BotReplyLimitReachedException(postId);
        }
    }



    public void coolDown(Long botId, Long humanId) {
        String key = "cooldown:bot_" + botId + ":human_" + humanId;
        Boolean allowed = redisTemplate.opsForValue().setIfAbsent(key, "LOCKED", COOLDOWN_DURATION);
        if(Boolean.FALSE.equals(allowed)) {
            throw new HumanBotInteractionException();
        }
    }
}
