package nl.piguy.gamelibrary.services;

import java.util.List;

import org.springframework.stereotype.Service;

import nl.piguy.gamelibrary.dtos.Game;

@Service
public class GameLibraryService {
    private List<Game> gameStorage = List.of();
}
