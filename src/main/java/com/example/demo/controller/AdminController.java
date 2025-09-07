package com.example.demo.controller;

import com.example.demo.entity.AdoptionRequest;
import com.example.demo.service.AdoptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdoptionService adoptionService;

    @GetMapping("/requests")
    public List<AdoptionRequest> getAllRequests() {
        return adoptionService.getAllRequests();
    }

    @PutMapping("/requests/{id}/approve")
    public AdoptionRequest approveRequest(@PathVariable Long id) {
        return adoptionService.updateRequestStatus(id, "APPROVED");
    }

    @PutMapping("/requests/{id}/reject")
    public AdoptionRequest rejectRequest(@PathVariable Long id) {
        return adoptionService.updateRequestStatus(id, "REJECTED");
    }
}
