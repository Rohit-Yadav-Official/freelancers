package com.jobapplication.freelancers;

import com.jobapplication.freelancers.dto.FreelancerWithReviewDto;
import com.jobapplication.freelancers.external.Reviews;

import java.util.List;

public class ReviewsMapper {

    public static FreelancerWithReviewDto mapFreelancerToReviews(
            Freelancer freelancer,
            List<Reviews> review
    ){
        FreelancerWithReviewDto reviewDto = new FreelancerWithReviewDto();
        reviewDto.setId(freelancer.getId());
        reviewDto.setName(freelancer.getName());
        reviewDto.setDescription(freelancer.getDescription());
        reviewDto.setReviews(review);
        reviewDto.setName(freelancer.getName());
        reviewDto.setLocation(freelancer.getLocation());
        reviewDto.setExpertise(freelancer.getExpertise());
        reviewDto.setUsername(freelancer.getUsername());
        reviewDto.setMoney(freelancer.getMoney());
        reviewDto.setPunchHiter(freelancer.getPunchHiter());
        reviewDto.setMoney(freelancer.getMoney());
        return reviewDto;

    }
}
