package com.jobapplication.freelancers.impl;

import com.jobapplication.freelancers.Clients.FreeLancerReviewsClient;

import com.jobapplication.freelancers.Freelancer;
import com.jobapplication.freelancers.Repo;
import com.jobapplication.freelancers.FreeLancerService;
import com.jobapplication.freelancers.ReviewsMapper;
import com.jobapplication.freelancers.dto.FreelancerWithReviewDto;
import com.jobapplication.freelancers.external.Reviews;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceImpl implements FreeLancerService {

    private final Repo repo;
    private final FreeLancerReviewsClient freelancerClient;

    @Autowired
    public ServiceImpl(Repo repo, FreeLancerReviewsClient freelancerClient) {
        this.repo = repo;
        this.freelancerClient = freelancerClient;
    }



    @Override
    public List<FreelancerWithReviewDto> getAllfreelancers() {
        List<FreelancerWithReviewDto> freelancersWithReviews = new ArrayList<>();
        List<Freelancer> freelancers = repo.findAll();

        for (Freelancer freelancer : freelancers) {
            Long id = freelancer.getId();
            List<Reviews> reviews = (List<Reviews>) freelancerClient.getAllReviews(id);
            FreelancerWithReviewDto freelancerWithReviewsDto = ReviewsMapper.mapFreelancerToReviews(freelancer, reviews);
            freelancersWithReviews.add(freelancerWithReviewsDto);
        }
        return freelancersWithReviews;
    }

    @Override
    public FreelancerWithReviewDto getById(Long id) {
        return repo.findById(id).map(freelancer -> {
            List<Reviews> reviews = (List<Reviews>) freelancerClient.getAllReviews(id);
            return ReviewsMapper.mapFreelancerToReviews(freelancer, reviews);
        }).orElse(null);
    }

    @Override
    public boolean addFreelancer(Freelancer freelancer) {
        if (freelancer == null || repo.existsById(freelancer.getId())) {
            return false;
        }
        repo.save(freelancer);
        return true;
    }

    @Override
    public boolean updateFreelancer(Freelancer freelancer) {
        if (freelancer == null || !repo.existsById(freelancer.getId())) {
            return false;
        }
        repo.save(freelancer);
        return true;
    }

    @Override
    public boolean deleteFreelancer(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
