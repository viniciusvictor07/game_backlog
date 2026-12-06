package com.vinicius.gamebacklog;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import org.springframework.lang.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<Game> getAllGames() {
        return gameService.findAll();
    }

    @PostMapping
    public Game createGame(@RequestBody @Valid Game game) {
        return gameService.createGame(game);
    }

    @PutMapping("/{id}")
    public Game updateGame(@PathVariable @Valid UUID id, @RequestBody @Valid Game game) {
        return gameService.updateGame(id, game);
    }

    @DeleteMapping("/{id}")
    public void deleteGame(@PathVariable UUID id) {
        gameService.deleteGame(id);
    }
}