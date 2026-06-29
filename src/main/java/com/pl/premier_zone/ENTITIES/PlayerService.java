package com.pl.premier_zone.ENTITIES;

import org.springframework.stereotype.Component;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

@Component
public class PlayerService {

	private final PlayerRepository playerRepository;
	
	@Autowired
	public PlayerService(PlayerRepository playerRepository) {
		this.playerRepository = playerRepository;
	}
	
	public List<PLAYER> getAllPlayers() {
	    return playerRepository.findAll();
	}
	
	public List<PLAYER> getPlayers(){
		return playerRepository.findAll();
	}
	
	public List<PLAYER> getPlayersFromTeam(String teamName){
		return playerRepository.findAll().stream()
				.filter(player -> teamName.equals(player.getTeamName()))
				.collect(Collectors.toList());
	}
	
    public List<PLAYER> getPlayersByName(String searchText) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getPlayerName().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<PLAYER> getPlayersByPos(String searchText) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getPosition().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<PLAYER> getPlayersByNation(String searchText) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getNation().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<PLAYER> getPlayersByTeamAndPosition(String team, String position){
        return playerRepository.findAll().stream()
                .filter(player -> team.equals(player.getTeamName()) && position.equals(player.getPosition()))
                .collect(Collectors.toList());
    }
    public PLAYER addPlayer(PLAYER player) {
        playerRepository.save(player);
        return player;
    }
    public PLAYER updatePlayer(PLAYER updatedPlayer) {
        Optional<PLAYER> existingPlayer = playerRepository.findByPlayerName(updatedPlayer.getPlayerName());
        
        if(existingPlayer.isEmpty()) {
        	PLAYER playerToUpdate = existingPlayer.get();
        	playerToUpdate.setPlayerName(updatedPlayer.getPlayerName());
        	playerToUpdate.setTeamName(updatedPlayer.getTeamName());
            playerToUpdate.setPosition(updatedPlayer.getPosition());
            playerToUpdate.setNation(updatedPlayer.getNation());
            
            playerRepository.save(playerToUpdate);
            return playerToUpdate;
        }
        
        return null;
        	
        }
    @Transactional
    public void deletePlayer(String playerName) {
        playerRepository.deleteByPlayerName(playerName);
    }
        
    }    
        
        
        
        
