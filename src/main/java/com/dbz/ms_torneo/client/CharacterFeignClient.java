package com.dbz.ms_torneo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.dbz.ms_torneo.dto.response.CharacterRemoteResponseDTO;

@FeignClient(name = "ms-character", url = "${character.service.url}")
public interface CharacterFeignClient {

    @GetMapping("/api/characters/name/{name}")
    CharacterRemoteResponseDTO getCharacterByName(@PathVariable("name") String name);
    

}
