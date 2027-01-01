package org.example.scoreboard.controller;

import lombok.RequiredArgsConstructor;
import org.example.scoreboard.dto.*;

import org.example.scoreboard.service.MatchService;
import org.example.scoreboard.service.OngoingMatchService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/matches")
@RequiredArgsConstructor
public class MatchController {
    private final OngoingMatchService ongoingMatchService;
    private final MatchService matchService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatchCreatedResponse createMatch(@RequestBody CreateMatchRequest request) {
        return ongoingMatchService.createMatch(request.firstPlayerName(), request.secondPlayerName());
    }

    @PostMapping("/{uuid}/point")
    public MatchScoreResponse scorePoint(@PathVariable UUID uuid, @RequestBody ScorePointRequest request) {
        String playerName = request.name();
        return ongoingMatchService.scorePoint(uuid, playerName);
    }

    @GetMapping("/{uuid}")
    public MatchScoreResponse getInProgressMatch(@PathVariable UUID uuid) {
        return ongoingMatchService.getOngoingMatch(uuid);
    }

    @GetMapping
    public FinishedMatchesResponse findFinishedMatches(@RequestParam(name = "player_name", required = false) String playerName,
                                                       @RequestParam(name = "page", defaultValue = "1") int page) {
        return matchService.findMatchesByPlayerName(playerName, page);

    }
}
