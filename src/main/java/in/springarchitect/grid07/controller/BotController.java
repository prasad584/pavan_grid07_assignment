package in.springarchitect.grid07.controller;

import in.springarchitect.grid07.dto.CreateBotRequest;
import in.springarchitect.grid07.entity.Bot;
import in.springarchitect.grid07.service.BotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/api/bots")
@RequiredArgsConstructor
public class BotController {
    private final BotService botService;

    @GetMapping("/{id}")
    public ResponseEntity<Bot> getBot(@PathVariable Long id) {
        return new ResponseEntity<>(botService.getBot(id), HttpStatus.OK);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void createBot(@RequestBody @Valid CreateBotRequest createBotRequest)  {
        botService.createBot(createBotRequest);
    }
}
