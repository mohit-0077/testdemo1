package com.example.demo.repository;

import com.example.demo.entity.AdoptionRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AdoptionRequestRepository extends JpaRepository<AdoptionRequest, Long> {
    List<AdoptionRequest> findByApplicantUserId(Long userId);
    List<AdoptionRequest> findByPetPetId(Long petId);
}
