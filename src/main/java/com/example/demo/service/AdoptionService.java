package com.example.demo.service;

import com.example.demo.entity.AdoptionRequest;
import com.example.demo.entity.Pet;
import com.example.demo.entity.User;
import com.example.demo.repository.AdoptionRequestRepository;
import com.example.demo.repository.PetRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdoptionService {

    @Autowired
    private AdoptionRequestRepository adoptionRequestRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private UserRepository userRepository;

    public AdoptionRequest applyForAdoption(AdoptionRequest request) {
        // Check pet exists
        Pet pet = petRepository.findById(request.getPet().getId())
                .orElseThrow(() -> new RuntimeException("Pet not found"));

        // Check applicant exists
        User user = userRepository.findById(request.getApplicant().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        request.setPet(pet);
        request.setApplicant(user);
        request.setStatus("PENDING");

        return adoptionRequestRepository.save(request);
    }

    public List<AdoptionRequest> getRequestsByUser(Long userId) {
        return adoptionRequestRepository.findByApplicantUserId(userId);
    }

    public List<AdoptionRequest> getRequestsByPet(Long petId) {
        return adoptionRequestRepository.findByPetPetId(petId);
    }

    public List<AdoptionRequest> getAllRequests() {
        return adoptionRequestRepository.findAll();
    }

    public AdoptionRequest updateRequestStatus(Long requestId, String status) {
        AdoptionRequest request = adoptionRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus(status);

        // if approved, mark pet as adopted
        if(status.equalsIgnoreCase("APPROVED")) {
            Pet pet = request.getPet();
            pet.setHealthStatus("ADOPTED");
            petRepository.save(pet);
        }

        return adoptionRequestRepository.save(request);
    }
}
