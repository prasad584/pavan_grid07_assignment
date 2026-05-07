package in.springarchitect.grid07.repository;

import in.springarchitect.grid07.entity.Bot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BotRepository extends JpaRepository<Bot, Long> {
    Optional<Bot> getBotById(Long id);

    boolean existsBotByName(String name);
}
