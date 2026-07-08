package com.dbz.ms_torneo.service;

import org.springframework.stereotype.Service;

import com.dbz.ms_torneo.client.CharacterFeignClient;
import com.dbz.ms_torneo.dto.request.TournamentRequestDTO;
import com.dbz.ms_torneo.dto.response.CharacterRemoteResponseDTO;
import com.dbz.ms_torneo.dto.response.TournamentResponseDTO;
import com.dbz.ms_torneo.exception.CharacterServiceException;

@Service
public class TournamentService {
    private final CharacterFeignClient characterFeignClient;

    public TournamentService(CharacterFeignClient characterFeignClient){
        this.characterFeignClient = characterFeignClient;
    }

    public TournamentResponseDTO registerFighter(TournamentRequestDTO tournamentRequestDTO){
        CharacterRemoteResponseDTO fighter;

        try{
            fighter = characterFeignClient.getCharacterByName(tournamentRequestDTO.getCharacterName());
        } catch (Exception ex) {
            throw new CharacterServiceException("No fue posible obtener la ficha del luchador desde el microservicio");
        }

        TournamentResponseDTO responseDTO = new TournamentResponseDTO();
        responseDTO.setTournamentName("Torneo de las Artes Marciales");
        responseDTO.setStatus("INSCRITO");
        responseDTO.setCharacterId(fighter.getId());
        responseDTO.setCharacterName(fighter.getName());
        responseDTO.setPlanet(fighter.getPlanet());
        responseDTO.setDescripcion(fighter.getDescripcion());
        responseDTO.setMessage("El luchador fue inscrito correctamente usando la ficha recuperada por Feign");

        return responseDTO;


    }

}
