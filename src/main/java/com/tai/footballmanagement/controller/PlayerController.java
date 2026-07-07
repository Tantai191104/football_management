package com.tai.footballmanagement.controller;
import com.tai.footballmanagement.model.Player;
import com.tai.footballmanagement.service.PlayerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {
    private final PlayerService playerService;
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }
    @GetMapping
    public List<Player> getPlayers() {
        return playerService.getAllPlayers();
    }
    @GetMapping("/hello")
    public String getHello(){
        return "Hello Spring Boot";
    }
}
