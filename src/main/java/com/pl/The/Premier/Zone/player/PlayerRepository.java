package com.pl.The.Premier.Zone.player;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, String> {
    void deleteByName(String playerName);
    Optional<Player> findByName(String name);

    // New efficient search methods:

    // Finds players whose team name matches exactly (case-insensitive search is recommended)
    List<Player> findByTeamIgnoreCase(String team);

    // Finds players whose name contains the search string (case-insensitive)
    List<Player> findByNameContainingIgnoreCase(String name);

    // Finds players whose position contains the search string (case-insensitive)
    List<Player> findByPositionContainingIgnoreCase(String position);

    // Finds players whose nation contains the search string (case-insensitive)
    List<Player> findByNationContainingIgnoreCase(String nation);

    // Finds players by exact team and exact position
    List<Player> findByTeamAndPosition(String team, String position);
}