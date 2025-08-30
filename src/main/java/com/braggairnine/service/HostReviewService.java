package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.HostReview;
import com.braggairnine.dto.HostReviewDTO;
import com.braggairnine.dto.HostReviewSearchDTO;
import com.braggairnine.dto.HostReviewPageDTO;
import com.braggairnine.dto.HostReviewConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostReviewService extends GenericService<HostReview, Integer> {

	List<HostReview> findAll();

	ResultDTO addHostReview(HostReviewDTO hostReviewDTO, RequestDTO requestDTO);

	ResultDTO updateHostReview(HostReviewDTO hostReviewDTO, RequestDTO requestDTO);

    Page<HostReview> getAllHostReviews(Pageable pageable);

    Page<HostReview> getAllHostReviews(Specification<HostReview> spec, Pageable pageable);

	ResponseEntity<HostReviewPageDTO> getHostReviews(HostReviewSearchDTO hostReviewSearchDTO);
	
	List<HostReviewDTO> convertHostReviewsToHostReviewDTOs(List<HostReview> hostReviews, HostReviewConvertCriteriaDTO convertCriteria);

	HostReviewDTO getHostReviewDTOById(Integer hostReviewId);



	
}
