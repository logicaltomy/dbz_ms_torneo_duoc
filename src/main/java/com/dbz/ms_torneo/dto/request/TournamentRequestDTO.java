package com.dbz.ms_torneo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TournamentRequestDTO {

    @NotBlank(message = "El nombre del luchador no puede venir vacio")
    private String characterName;

}
