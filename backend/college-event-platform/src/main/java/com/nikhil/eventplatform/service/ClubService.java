package com.nikhil.eventplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.entity.Club;
import com.nikhil.eventplatform.exception.ResourceNotFoundException;
import com.nikhil.eventplatform.repository.ClubRepository;

@Service
public class ClubService {

    private final ClubRepository clubRepository;

    public ClubService(
            ClubRepository clubRepository) {

        this.clubRepository =
                clubRepository;
    }

    public Club createClub(
            Club club) {

        if(clubRepository.findByName(
                club.getName()).isPresent()) {

            throw new RuntimeException(
                    "Club already exists");
        }

        return clubRepository.save(club);
    }

    public List<Club> getAllClubs() {

        return clubRepository.findAll();
    }

    public Club getClubById(
            Long id) {

        return clubRepository.findById(id)

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                "Club not found"));
    }

    public void deleteClub(
            Long id) {

        Club club =
                getClubById(id);

        clubRepository.delete(club);
    }
}