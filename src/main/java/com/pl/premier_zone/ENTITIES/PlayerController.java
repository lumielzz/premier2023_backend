package com.pl.premier_zone.ENTITIES;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
;


@RestController
@RequestMapping(path ="api/v1/player")
public class PlayerController {
	
	private final PlayerService playerService;
	
	@Autowired
	public PlayerController(PlayerService playerService) {
		this.playerService= playerService;	
	}
	
	@GetMapping
	public List<PLAYER> getPlayers(
			@RequestParam(required = false) String Player_name,
			@RequestParam(required = false) String Team_name,
			@RequestParam(required = false) String Nation,
			@RequestParam(required = false) String Position){
		if(Team_name != null && Position != null) {
			return playerService.getPlayersByTeamAndPosition(Team_name, Position);
		}
		else if(Team_name != null) {
			return playerService.getPlayersFromTeam(Team_name);
		}
		else if(Player_name != null) {
			return playerService.getPlayersByName(Player_name);
		}
		else if (Nation != null) {
			return playerService.getPlayersByNation(Nation);
		}
		else if (Position !=null) {
			return playerService.getPlayersByPos(Position);
		}
		return playerService.getAllPlayers();
      }
	
	@PostMapping
	public ResponseEntity<PLAYER> addPlayer(@RequestBody PLAYER player){
		PLAYER createdPlayer = playerService.addPlayer(player);
	 return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
		
	 }
	
	@PutMapping
	public ResponseEntity<PLAYER> updatePlayer(@RequestBody PLAYER player){
		
		PLAYER updatePlayer = playerService.updatePlayer(player);
		
		if(updatePlayer != null) {
		return new ResponseEntity<>(updatePlayer, HttpStatus.OK);
	 
		 }
		
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	  }
	
	@DeleteMapping("/{playerName}")
	public ResponseEntity<String> deletePlayer(@PathVariable String playerName){
	     playerService.deletePlayer(playerName);
	     
	     return new ResponseEntity<>("Player deleted succesfully", HttpStatus.OK);
	 	
	 }
	
	}
	

