package com.pedlro.dslist.services;

import com.pedlro.dslist.dto.GameMinDTO;
import com.pedlro.dslist.entities.Game;
import com.pedlro.dslist.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServices {

    @Autowired
    private GameRepository gameRepository;

    public List<GameMinDTO> findAll() {

        List<Game> result = gameRepository.findAll();
       return result.stream().map(x -> new GameMinDTO(x)).toList();


    }
}
