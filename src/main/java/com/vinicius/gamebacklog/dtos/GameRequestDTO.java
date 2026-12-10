package com.vinicius.gamebacklog.dtos;

public record GameRequestDTO(String title,
                             String coverUrl,
                             String franchise,
                             String platform,
                             Integer releaseYear,
                             String status,
                             Double rating,
                             String review) {
}
