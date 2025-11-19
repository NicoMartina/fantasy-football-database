package com.pl.The.Premier.Zone.player;


import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PlayerService {
    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public List<Player> getPlayers(){
        return playerRepository.findAll();
    }

    // --- Efficient Search Methods ---

    public List<Player> getPlayerByTeamName(String teamName){
        //Uses the new repository method
        return playerRepository.findByTeamIgnoreCase(teamName);
    }

    public List<Player> getPlayerByName(String searchText) {
        //Uses the new repository method
        return playerRepository.findByNameContainingIgnoreCase(searchText);
    }

    public List<Player> getPlayerByPosition(String searchText){
        //Uses the new repository method
        return playerRepository.findByPositionContainingIgnoreCase(searchText);
    }

    public List<Player> getPlayerByNation(String searchText) {
        //Uses the new repository method
        return playerRepository.findByNationContainingIgnoreCase(searchText);
    }

    public List<Player> getPlayerByTeamAndPosition(String team, String position) {
        //Uses the new repository method
        return playerRepository.findByTeamAndPosition(team, position);
    }

    // --- CRUD Operations ---

    public Player addPlayer(Player player){
        playerRepository.save(player);
        return player;
    }

    public Player updatePlayer(Player updatePlayer) {
        Optional<Player> existingPlayer = playerRepository.findByName(updatePlayer.getName());

        if (existingPlayer.isPresent()){
            Player playerToUpdate = existingPlayer.get();

            //note: you should update all fields, not just name, team, position, nation.
            playerToUpdate.setName(updatePlayer.getName());
            playerToUpdate.setTeam(updatePlayer.getTeam());
            playerToUpdate.setPosition(updatePlayer.getPosition());
            playerToUpdate.setNation(updatePlayer.getNation());
            // Add updates for other fields (age, goals, etc.) here...

            playerRepository.save(playerToUpdate);
            return playerToUpdate;
        }

        return null;
    }

    @Transactional
    public void deleteByName(String playerName){
        playerRepository.deleteByName(playerName);
    }

}
