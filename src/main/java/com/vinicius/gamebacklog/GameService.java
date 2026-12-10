package com.vinicius.gamebacklog;

import com.vinicius.gamebacklog.dtos.GameRequestDTO;
import com.vinicius.gamebacklog.dtos.GameResponseDTO;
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

    public List<GameResponseDTO> findAll() {
        return gameRepository.findAll().stream().map(this::toResponseDTO).toList();
    }

    public GameResponseDTO createGame(GameRequestDTO requestDTO) {
        var game = new Game(
                requestDTO.title(),
                requestDTO.coverUrl(),
                requestDTO.franchise(),
                requestDTO.platform(),
                requestDTO.releaseYear(),
                requestDTO.status(),
                requestDTO.rating(),
                requestDTO.review()
        );
        var savedGame = gameRepository.save(game);
        return toResponseDTO(savedGame);
    }

    public GameResponseDTO updateGame(UUID id, GameRequestDTO requestDTO) {
        var game = findEntityById(id);

        game.setTitle(requestDTO.title());
        game.setCoverUrl(requestDTO.coverUrl());
        game.setFranchise(requestDTO.franchise());
        game.setPlatform(requestDTO.platform());
        game.setReleaseYear(requestDTO.releaseYear());
        game.setStatus(requestDTO.status());
        game.setRating(requestDTO.rating());
        game.setReview(requestDTO.review());
        var savedGame = gameRepository.save(game);
        return toResponseDTO(savedGame);
    }

    public void deleteGame(UUID id) {
        var game = findEntityById(id);
        gameRepository.delete(game);
    }

    public GameResponseDTO findById(UUID id) {
        var game = findEntityById(id);
        return toResponseDTO(game);
    }

    private Game findEntityById(UUID id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found"));
    }

    public GameResponseDTO toResponseDTO(Game game) {
        return new GameResponseDTO(
                game.getId(),
                game.getTitle(),
                game.getCoverUrl(),
                game.getFranchise(),
                game.getPlatform(),
                game.getReleaseYear(),
                game.getStatus(),
                game.getRating(),
                game.getReview(),
                game.getCreatedAt(),
                game.getUpdatedAt());
    }

}
