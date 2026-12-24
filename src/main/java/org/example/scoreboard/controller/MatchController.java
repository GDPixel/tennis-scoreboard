package org.example.scoreboard.controller;

import lombok.RequiredArgsConstructor;
import org.example.scoreboard.dto.MatchScoreResponse;
import org.example.scoreboard.dto.MatchCreatedResponse;

import org.example.scoreboard.dto.CreateMatchRequest;
import org.example.scoreboard.dto.ScorePointRequest;
import org.example.scoreboard.service.OngoingMatchService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/matches")
@RequiredArgsConstructor
public class MatchController {
    private final OngoingMatchService ongoingMatchService;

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

    @PostMapping("/{uuid}")
    public MatchScoreResponse getInProgressMatch(@PathVariable UUID uuid) {
        return ongoingMatchService.getInProgressMatch(uuid);
    }
}
