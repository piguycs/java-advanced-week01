package nl.piguy.gamelibrary.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import nl.piguy.gamelibrary.dtos.Game;
import nl.piguy.gamelibrary.dtos.GameCreateRequest;
import nl.piguy.gamelibrary.services.GameLibraryService;

@RestController
@RequestMapping("/games")
public class GameLibraryController {
    private final GameLibraryService service;

    public GameLibraryController(GameLibraryService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Game>> getAllGames() {
        return ResponseEntity.ok(service.getAllGames());
    }

    @GetMapping("{id}")
    public ResponseEntity<Game> getGameById(@PathVariable long id) {
        return service.getGameById(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Game> addNewGame(@RequestBody GameCreateRequest request) {
        return service.addNewGame(request)
                .map(game -> new ResponseEntity<Game>(game, HttpStatus.CREATED))
                .orElse(new ResponseEntity<>(HttpStatus.BAD_REQUEST));
    }

    @PutMapping("{id}")
    public ResponseEntity<Game> modifyGame(@PathVariable long id, @RequestBody GameCreateRequest request) {
        return service.modifyGame(id, request)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable long id) {
        if (service.deleteGame(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
