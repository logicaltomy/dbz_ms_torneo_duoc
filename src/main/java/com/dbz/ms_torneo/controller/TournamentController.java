package com.dbz.ms_torneo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dbz.ms_torneo.dto.request.TournamentRequestDTO;
import com.dbz.ms_torneo.dto.response.TournamentResponseDTO;
import com.dbz.ms_torneo.service.TournamentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/tournament")
public class TournamentController {

    private final TournamentService tournamentService;

    public TournamentController(TournamentService tournamentService){
        this.tournamentService = tournamentService;
    }

    @PostMapping("/register")
    public TournamentResponseDTO registerFighter(
        @Valid @RequestBody TournamentRequestDTO tournamentRequestDTO
    ){
        return tournamentService.registerFighter(tournamentRequestDTO);
    }

}
