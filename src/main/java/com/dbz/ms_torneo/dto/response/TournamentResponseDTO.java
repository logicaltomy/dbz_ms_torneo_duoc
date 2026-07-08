package com.dbz.ms_torneo.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TournamentResponseDTO {
    private String tournamentName;
    private String status;
    private Long characterId;
    private String characterName;
    private String planet;
    private String descripcion;
    private String message;

}
