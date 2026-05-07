package in.springarchitect.grid07.service;

import in.springarchitect.grid07.dto.CreateBotRequest;
import in.springarchitect.grid07.entity.Bot;
import in.springarchitect.grid07.exception.BotAlreadyPresentException;
import in.springarchitect.grid07.exception.BotNotFoundException;
import in.springarchitect.grid07.repository.BotRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BotService {
    private final BotRepository botRepository;

    @Transactional(readOnly = true)
    public Bot getBot(Long id) {
        return botRepository.getBotById(id).orElseThrow(
                BotNotFoundException::new
        );
    }

    @Transactional
    public void createBot(CreateBotRequest createBotRequest) {
        if(!botRepository.existsBotByName(createBotRequest.getName())) {
            Bot bot = new Bot();
            BeanUtils.copyProperties(createBotRequest, bot);
            botRepository.save(bot);
        }
        else {
            throw new BotAlreadyPresentException();
        }
    }
}
