package com.example.demo.service;

import com.example.demo.entity.Pet;
import com.example.demo.entity.User;
import com.example.demo.repository.PetRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private UserRepository userRepository;

    public Pet addPet(Pet pet) {
        return petRepository.save(pet);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Pet getPetById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found"));
    }

    public List<Pet> searchPets(String type, String breed, Integer age) {
        if(type != null) return petRepository.findByType(type);
        if(breed != null) return petRepository.findByBreed(breed);
        if(age != null) return petRepository.findByAgeLessThanEqual(age);
        return petRepository.findAll();
    }

    public Pet updatePet(Long id, Pet updatedPet) {
        Pet pet = getPetById(id);
        pet.setName(updatedPet.getName());
        pet.setType(updatedPet.getType());
        pet.setBreed(updatedPet.getBreed());
        pet.setAge(updatedPet.getAge());
        pet.setGender(updatedPet.getGender());
        pet.setDescription(updatedPet.getDescription());
        pet.setHealthStatus(updatedPet.getHealthStatus());
        pet.setPhotoUrl(updatedPet.getPhotoUrl());
        return petRepository.save(pet);
    }

    public void deletePet(Long id) {
        petRepository.deleteById(id);
    }
}
