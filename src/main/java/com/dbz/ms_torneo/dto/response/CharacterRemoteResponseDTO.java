package com.dbz.ms_torneo.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CharacterRemoteResponseDTO {
    private Long id;
    private String name;
    private String planet;
    private String descripcion;
}
