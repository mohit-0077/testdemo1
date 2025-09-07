package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdoptionRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private User applicant;

    @ManyToOne
    private Pet pet;

    private String status;   // PENDING, APPROVED, REJECTED
    
        public Long getId() {
            return id;
        }
    
        public void setId(Long id) {
            this.id = id;
        }
    
        public User getApplicant() {
            return applicant;
        }
    
        public void setApplicant(User applicant) {
            this.applicant = applicant;
        }
    
        public Pet getPet() {
            return pet;
        }
    
        public void setPet(Pet pet) {
            this.pet = pet;
        }
    
        public String getStatus() {
            return status;
        }
    
        public void setStatus(String status) {
            this.status = status;
        }
    
        @Override
        public String toString() {
            return "AdoptionRequest{" +
                    "id=" + id +
                    ", applicant=" + applicant +
                    ", pet=" + pet +
                    ", status='" + status + '\'' +
                    '}';
        }
}
