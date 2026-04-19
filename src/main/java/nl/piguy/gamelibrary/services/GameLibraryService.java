package nl.piguy.gamelibrary.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import nl.piguy.gamelibrary.dtos.Game;
import nl.piguy.gamelibrary.dtos.GameCreateRequest;

@Service
public class GameLibraryService {

    public GameLibraryService() {
        // start off with some sample data, no migrations as this is just an assignment
        addNewGame(new GameCreateRequest("Hollow Kinght: Silksong", "metroidvania", "PC"));
        addNewGame(new GameCreateRequest("Warframe", "mmo", "PC"));
        addNewGame(new GameCreateRequest("Factorio", "factory", "PC"));
        addNewGame(new GameCreateRequest("GT:NH", "pain", "PC"));
    }

    private AtomicLong nextId = new AtomicLong(0); // use this next
    private ArrayList<Game> gameStorage = new ArrayList<>();

    public List<Game> getAllGames() {
        return List.copyOf(gameStorage);
    }

    public Optional<Game> getGameById(long id) {
        return gameStorage.stream()
                .filter(game -> game.id() == id)
                .findFirst();
    }

    // Annoyingly, Java does not have Results... best to just return an optional I
    // guess, because there is only one singular error condition? might make my own
    // result library for future assignments
    public Optional<Game> addNewGame(GameCreateRequest game) {
        boolean duplicate = gameStorage.stream()
                .anyMatch(g -> g.title().equals(game.title()) && g.platform().equals(game.platform()));

        if (duplicate) {
            return Optional.empty();
        }

        Game newGame = new Game(nextId.getAndIncrement(), game.title(), game.genre(), game.platform());
        gameStorage.add(newGame);

        return Optional.of(newGame);
    }

    public Optional<Game> modifyGame(long id, GameCreateRequest game) {
        for (int i = 0; i < gameStorage.size(); i++) {
            Game existing = gameStorage.get(i);
            if (existing.id() == id) {
                String title = game.title() != null ? game.title() : existing.title();
                String genre = game.genre() != null ? game.genre() : existing.genre();
                String platform = game.platform() != null ? game.platform() : existing.platform();

                Game newGame = new Game(id, title, genre, platform);
                gameStorage.set(i, newGame);

                return Optional.of(newGame);
            }
        }

        return Optional.empty();
    }

    public boolean deleteGame(long id) {
        return gameStorage.removeIf(g -> g.id() == id);
    }
}
