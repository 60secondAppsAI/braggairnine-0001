package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.GuestReview;
import com.braggairnine.dto.GuestReviewDTO;
import com.braggairnine.dto.GuestReviewSearchDTO;
import com.braggairnine.dto.GuestReviewPageDTO;
import com.braggairnine.dto.GuestReviewConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GuestReviewService extends GenericService<GuestReview, Integer> {

	List<GuestReview> findAll();

	ResultDTO addGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO);

	ResultDTO updateGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO);

    Page<GuestReview> getAllGuestReviews(Pageable pageable);

    Page<GuestReview> getAllGuestReviews(Specification<GuestReview> spec, Pageable pageable);

	ResponseEntity<GuestReviewPageDTO> getGuestReviews(GuestReviewSearchDTO guestReviewSearchDTO);
	
	List<GuestReviewDTO> convertGuestReviewsToGuestReviewDTOs(List<GuestReview> guestReviews, GuestReviewConvertCriteriaDTO convertCriteria);

	GuestReviewDTO getGuestReviewDTOById(Integer guestReviewId);



	
}
