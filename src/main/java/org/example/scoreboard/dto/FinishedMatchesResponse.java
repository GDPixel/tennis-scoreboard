package org.example.scoreboard.dto;

import java.util.List;

public record FinishedMatchesResponse(List<FinishedMatchDto> matches, int currentPage, int totalPages)   {
}
