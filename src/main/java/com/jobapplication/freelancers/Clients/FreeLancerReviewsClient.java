package com.jobapplication.freelancers.Clients;

import com.jobapplication.freelancers.external.Reviews;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="FREELANCERREVIEW")
public interface FreeLancerReviewsClient {

    @GetMapping("/freelancerReview")
    List<Reviews> getAllReviews(@RequestParam("freelancerId") Long freelancerId);


}
