package org.example.scoreboard.mapper;

import org.example.scoreboard.dto.FinishedMatchDto;
import org.example.scoreboard.entity.Match;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FinishedMatchMapper {
    @Mapping(target = "firstPlayerName", source = "player1.name")
    @Mapping(target = "secondPlayerName", source = "player2.name")
    @Mapping(target = "winnerName", source = "winner.name")
    FinishedMatchDto toDto(Match match);

    List<FinishedMatchDto> toDto(List<Match> matches);
}
