package com.example.demo.controller;

import com.example.demo.entity.AdoptionRequest;
import com.example.demo.service.AdoptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adoptions")
@CrossOrigin(origins = "*")
public class AdoptionController {

    @Autowired
    private AdoptionService adoptionService;

    @PostMapping("/apply")
    public AdoptionRequest applyForAdoption(@RequestBody AdoptionRequest request) {
        return adoptionService.applyForAdoption(request);
    }

    @GetMapping("/myRequests/{userId}")
    public List<AdoptionRequest> getMyRequests(@PathVariable Long userId) {
        return adoptionService.getRequestsByUser(userId);
    }

    @GetMapping("/pet/{petId}")
    public List<AdoptionRequest> getRequestsForPet(@PathVariable Long petId) {
        return adoptionService.getRequestsByPet(petId);
    }
}
