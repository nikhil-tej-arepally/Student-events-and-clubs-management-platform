package com.nikhil.eventplatform.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.eventplatform.entity.Club;

public interface ClubRepository
        extends JpaRepository<Club, Long> {

    Optional<Club> findByName(
            String name);
}