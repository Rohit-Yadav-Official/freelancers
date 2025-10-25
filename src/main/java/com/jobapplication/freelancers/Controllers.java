package com.jobapplication.freelancers;


import com.jobapplication.freelancers.dto.FreelancerWithReviewDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/freelancer")
public class Controllers {


    public FreeLancerService freeLancerservice;
    public Controllers(FreeLancerService freeLancerservice) {
        this.freeLancerservice = freeLancerservice;
    }

    @GetMapping()
    public List<FreelancerWithReviewDto> getAllFreelancers() {

       return freeLancerservice.getAllfreelancers();

    }

    @GetMapping("/{id}")
    public FreelancerWithReviewDto getFreelancerById(@PathVariable Long id) {

        return freeLancerservice.getById(id);
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @PostMapping()
    public ResponseEntity<String> addFreelancer(@RequestBody Freelancer freelancer) {
      boolean added = freeLancerservice.addFreelancer(freelancer);
      if(added) {
          return ResponseEntity.ok("Freelancer added successfully");
      }
      return ResponseEntity.badRequest().body("Freelancer not added");
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @PutMapping
    public ResponseEntity<String> updateFreelancer(@RequestBody Freelancer freelancer) {
        boolean update=freeLancerservice.updateFreelancer(freelancer);
        if(update) {
            return ResponseEntity.ok("Freelancer updated successfully");
        }
        return ResponseEntity.badRequest().body("Freelancer not updated");
    }
    @PreAuthorize("hasRole('ROLE_USER')")
    @DeleteMapping
    public ResponseEntity<String> deleteFreelancer(@PathVariable Long id) {
        boolean del=freeLancerservice.deleteFreelancer(id);
        if(del) {
            return ResponseEntity.ok("Freelancer deleted successfully");
        }
        return ResponseEntity.badRequest().body("Freelancer not deleted");
    }





}
