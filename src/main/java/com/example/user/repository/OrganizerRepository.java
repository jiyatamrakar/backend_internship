package com.example.user.repository;

import com.example.user.entity.Organizer;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface OrganizerRepository extends JpaRepository<Organizer, Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

   @Query(value = 
        "SELECT organizer_code FROM organizers ORDER BY id DESC FETCH FIRST 1 ROWS ONLY",
        nativeQuery = true)
    String findLastOrganizerCode();

    @Query("""
        SELECT o FROM Organizer o
        WHERE LOWER(o.name) LIKE %:query%
           OR LOWER(o.email) LIKE %:query%
           OR LOWER(o.phone) LIKE %:query%
        """)
    Page<Organizer> searchOrganizers(String query, Pageable pageable);
     List<Organizer> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String name, String email);
}
