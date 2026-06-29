package com.pl.premier_zone.ENTITIES;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends JpaRepository<PLAYER, String> {
    void deleteByPlayerName(String playerName);
    Optional<PLAYER> findByPlayerName(String playerName);
}

