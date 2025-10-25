package com.jobapplication.freelancers;

import com.jobapplication.freelancers.dto.FreelancerWithReviewDto;

import java.util.List;

public interface FreeLancerService {
    List<FreelancerWithReviewDto> getAllfreelancers();
    FreelancerWithReviewDto getById(Long id);
    boolean addFreelancer(Freelancer freelancer);
    boolean updateFreelancer(Freelancer freelancer);
    boolean deleteFreelancer(Long id);



}
