package nl.piguy.gamelibrary.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import nl.piguy.gamelibrary.services.GameLibraryService;

@RestController
@RequestMapping("games")
public class GameLibraryController {
    GameLibraryService service;

    public GameLibraryController(GameLibraryService service) {
        this.service = service;
    }

    /// Returns all games
    @GetMapping
    public ResponseEntity<List<String>> getAllGames() {
        return ResponseEntity.ok(List.of());
    }

    /// Returns all games
    @GetMapping
    @RequestMapping("{id}")
    public ResponseEntity<String> getGameById(@PathVariable String id) {
        return ResponseEntity.ok("Hello, World" + id);
    }
}
