package com.pl.premier_zone.ENTITIES;

import jakarta.persistence.*;

@Entity
@Table(name="player_statistic")
public class PLAYER {

    @Id
    @Column(name="player_name", unique=true)
    private String playerName;

    private String nation;
    private String position;
    private Double age;

    @Column(name="matches_played")
    private Double matchesPlayed;

    private Double goals;
    private Double assists;

    @Column(name="penalties_scored")
    private Double penaltiesScored;

    @Column(name="yellow_cards")
    private Double yellowCards;

    @Column(name="red_cards")
    private Double redCards;

    @Column(name="expected_goals")
    private Double expectedGoals;

    @Column(name="expected_assists")
    private Double expectedAssists;

    @Column(name="team_name")
    private String teamName;

    public PLAYER() {}

    public PLAYER(String playerName, String nation, String position, Double age, Double matchesPlayed,
                  Double goals, Double assists, Double penaltiesScored, Double yellowCards,
                  Double redCards, Double expectedGoals, Double expectedAssists, String teamName) {
        this.playerName = playerName;
        this.nation = nation;
        this.position = position;
        this.age = age;
        this.matchesPlayed = matchesPlayed;
        this.goals = goals;
        this.assists = assists;
        this.penaltiesScored = penaltiesScored;
        this.yellowCards = yellowCards;
        this.redCards = redCards;
        this.expectedGoals = expectedGoals;
        this.expectedAssists = expectedAssists;
        this.teamName = teamName;
    }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public String getNation() { return nation; }
    public void setNation(String nation) { this.nation = nation; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Double getAge() { return age; }
    public void setAge(Double age) { this.age = age; }

    public Double getMatchesPlayed() { return matchesPlayed; }
    public void setMatchesPlayed(Double matchesPlayed) { this.matchesPlayed = matchesPlayed; }

    public Double getGoals() { return goals; }
    public void setGoals(Double goals) { this.goals = goals; }

    public Double getAssists() { return assists; }
    public void setAssists(Double assists) { this.assists = assists; }

    public Double getPenaltiesScored() { return penaltiesScored; }
    public void setPenaltiesScored(Double penaltiesScored) { this.penaltiesScored = penaltiesScored; }

    public Double getYellowCards() { return yellowCards; }
    public void setYellowCards(Double yellowCards) { this.yellowCards = yellowCards; }

    public Double getRedCards() { return redCards; }
    public void setRedCards(Double redCards) { this.redCards = redCards; }

    public Double getExpectedGoals() { return expectedGoals; }
    public void setExpectedGoals(Double expectedGoals) { this.expectedGoals = expectedGoals; }

    public Double getExpectedAssists() { return expectedAssists; }
    public void setExpectedAssists(Double expectedAssists) { this.expectedAssists = expectedAssists; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }
}