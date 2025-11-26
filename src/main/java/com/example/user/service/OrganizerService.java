package com.example.user.service;

import com.example.user.dto.OrganizerCreateDto;
import com.example.user.dto.OrganizerListDto;
import com.example.user.entity.Organizer;
import com.example.user.exception.ResourceNotFoundException;
import com.example.user.repository.OrganizerRepository;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrganizerService {

    private final OrganizerRepository organizerRepository;
    private final ModelMapper mapper;

    public OrganizerService(OrganizerRepository organizerRepository, ModelMapper mapper) {
        this.organizerRepository = organizerRepository;
        this.mapper = mapper;
    }

    public Organizer createOrganizer(OrganizerCreateDto dto) {
        Organizer organizer = mapper.map(dto, Organizer.class);
        return organizerRepository.save(organizer);
    }

    public Organizer getOrganizerById(Long id) {
        return organizerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organizer not found with id " + id));
    }

    public List<OrganizerListDto> searchOrganizers(String q, int page, int size) {

        List<Organizer> list = organizerRepository.findAll().stream()
                .filter(org -> {
                    if (q == null || q.isEmpty()) return true;
                    String lower = q.toLowerCase();
                    return (org.getName() != null && org.getName().toLowerCase().contains(lower))
                            || (org.getEmail() != null && org.getEmail().toLowerCase().contains(lower));
                })
                .collect(Collectors.toList());

        return list.stream()
                .map(org -> mapper.map(org, OrganizerListDto.class))
                .collect(Collectors.toList());
    }
}
