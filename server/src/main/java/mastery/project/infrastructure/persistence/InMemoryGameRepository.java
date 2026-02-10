package mastery.project.infrastructure.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import mastery.project.application.port.out.GameRepository;
import mastery.project.domain.model.GameSession;

@Repository
public class InMemoryGameRepository implements GameRepository {
    private static final Map<UUID, GameSession> store = new ConcurrentHashMap<>();

    public void save(GameSession game) {
        store.put(game.getId(), game);
    };

    public GameSession loadGame(UUID id) {
        return store.get(id);
    }

    public List<GameSession> findAll() {
       return new ArrayList<>(store.values()); 
    }
}
