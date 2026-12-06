package com.vinicius.gamebacklog;

import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    public Game createGame(Game game) {
        return gameRepository.save(game);
    }

    public Game updateGame(UUID id, Game game) {
        Game updatedGame = gameRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found"));

        updatedGame.setTitle(game.getTitle());
        updatedGame.setCoverUrl(game.getCoverUrl());
        updatedGame.setFranchise(game.getFranchise());
        updatedGame.setPlatform(game.getPlatform());
        updatedGame.setReleaseYear(game.getReleaseYear());
        updatedGame.setStatus(game.getStatus());
        updatedGame.setRating(game.getRating());
        updatedGame.setReview(game.getReview());
        return gameRepository.save(updatedGame);
    }

    public void deleteGame(UUID id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found"));
        gameRepository.delete(game);
    }
}
