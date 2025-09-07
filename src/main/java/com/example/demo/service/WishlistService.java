package com.example.demo.service;

import com.example.demo.entity.Pet;
import com.example.demo.entity.User;
import com.example.demo.entity.Wishlist;
import com.example.demo.repository.PetRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PetRepository petRepository;

    public Wishlist addToWishlist(Long userId, Long petId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet not found"));

        if(wishlistRepository.existsByUserIdAndPetId(userId, petId))
            throw new RuntimeException("Pet already in wishlist");

        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setPet(pet);

        return wishlistRepository.save(wishlist);
    }

    public List<Wishlist> getWishlistByUser(Long userId) {
        return wishlistRepository.findByUserId(userId);
    }

    public void removeFromWishlist(Long userId, Long petId) {
        List<Wishlist> list = wishlistRepository.findByUserId(userId);
        list.stream()
                .filter(w -> w.getPet().getPetId().equals(petId))
                .findFirst()
                .ifPresent(w -> wishlistRepository.delete(w));
    }
}
