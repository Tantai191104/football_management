package com.tai.footballmanagement.service;

import com.tai.footballmanagement.model.Player;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlayerService {
    public final List<Player> players = new ArrayList<>();
    public List<Player> getAllPlayers(){
        Player ronaldo = new Player("1","Ronaldo",40,"ST","Al Nassr",15000000);
        Player messi = new Player("2","Messi",39,"RW","Inter Miami",18000000);
        players.add(ronaldo);
        players.add(messi);
        return players;
    }
}
