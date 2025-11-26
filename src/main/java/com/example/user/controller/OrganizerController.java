package com.example.user.controller;

import com.example.user.dto.OrganizerCreateDto;
import com.example.user.dto.OrganizerListDto;
import com.example.user.entity.Organizer;
import com.example.user.service.OrganizerService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {
    private final OrganizerService organizerService;

    public OrganizerController(OrganizerService organizerService) {
        this.organizerService = organizerService;
    }

    @PostMapping
    public ResponseEntity<Organizer> create(@RequestBody OrganizerCreateDto dto) {
        Organizer saved = organizerService.createOrganizer(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Organizer> getById(@PathVariable Long id) {
        Organizer organizer = organizerService.getOrganizerById(id);
        
        return ResponseEntity.ok(organizer);
    }

    @GetMapping("/search")
    public ResponseEntity<List<OrganizerListDto>> search(
            @RequestParam String q) {

        List<OrganizerListDto> result =
                organizerService.searchOrganizers(q, 0, 10);

        return ResponseEntity.ok(result);
    }
}
