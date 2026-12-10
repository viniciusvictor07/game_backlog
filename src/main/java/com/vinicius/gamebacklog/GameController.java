package com.vinicius.gamebacklog;

import com.vinicius.gamebacklog.dtos.GameRequestDTO;
import com.vinicius.gamebacklog.dtos.GameResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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
    public List<GameResponseDTO> getAllGames() {
        return gameService.findAll();
    }

    @GetMapping("/{id}")
    public GameResponseDTO getGameById(@PathVariable UUID id) {
        return gameService.findById(id);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameResponseDTO createGame(@RequestBody @Valid GameRequestDTO requestDTO) {
        return gameService.createGame(requestDTO);
    }

    @PutMapping("/{id}")
    public GameResponseDTO updateGame(@PathVariable UUID id, @RequestBody @Valid GameRequestDTO requestDTO) {
        return gameService.updateGame(id, requestDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable UUID id) {
        gameService.deleteGame(id);
    }
}