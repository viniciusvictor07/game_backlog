package com.vinicius.gamebacklog.dtos;

import java.time.Instant;
import java.util.UUID;

public record GameResponseDTO(UUID id,
                              String title,
                              String coverUrl,
                              String franchise,
                              String platform,
                              Integer releaseYear,
                              String status,
                              Double rating,
                              String review,
                              Instant createdAt,
                              Instant updatedAt) {
}
