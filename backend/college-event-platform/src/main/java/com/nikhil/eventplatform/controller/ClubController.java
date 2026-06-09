package com.nikhil.eventplatform.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.nikhil.eventplatform.entity.Club;
import com.nikhil.eventplatform.service.ClubService;

@RestController
@RequestMapping("/clubs")
public class ClubController {

    private final ClubService clubService;

    public ClubController(
            ClubService clubService) {

        this.clubService = clubService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Club createClub(
            @RequestBody Club club) {

        return clubService.createClub(
                club);
    }

    @GetMapping
    public List<Club> getAllClubs() {

        return clubService.getAllClubs();
    }

    @GetMapping("/{id}")
    public Club getClubById(
            @PathVariable Long id) {

        return clubService.getClubById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteClub(
            @PathVariable Long id) {

        clubService.deleteClub(id);

        return "Club deleted successfully";
    }
}