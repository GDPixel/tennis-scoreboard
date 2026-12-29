package org.example.scoreboard.mapper;

import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.domain.PlayerSide;
import org.example.scoreboard.domain.Point;
import org.example.scoreboard.dto.MatchScoreResponse;
import org.example.scoreboard.dto.PlayerScoreDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = PlayerSide.class)
public interface MatchScoreMapper {
    @Mapping(target = "firstPlayer", expression = "java(toPlayerScoreDto(match, PlayerSide.FIRST))")
    @Mapping(target = "secondPlayer", expression = "java(toPlayerScoreDto(match, PlayerSide.SECOND))")
    @Mapping(target = "winnerName", source = "winnerName")
    MatchScoreResponse toDto(OngoingMatch match);

    default PlayerScoreDto toPlayerScoreDto(OngoingMatch match, PlayerSide side) {
        String name = side == PlayerSide.FIRST
                ? match.getFirstPlayerName()
                : match.getSecondPlayerName();

        Point points = match.getPoints(side);
        String displayPoints = points != null ? points.getDisplayValue() : null;

        return new PlayerScoreDto(
                name,
                displayPoints,
                match.getGames(side),
                match.getSets(side),
                match.getTieBreakPoints(side)
        );
    }
}
