package com.braggairnine.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.braggairnine.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairnine.domain.GuestReview;
import com.braggairnine.dto.GuestReviewDTO;
import com.braggairnine.dto.GuestReviewSearchDTO;
import com.braggairnine.dto.GuestReviewPageDTO;
import com.braggairnine.service.GuestReviewService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/guestReview")
@RestController
public class GuestReviewController {

	private final static Logger logger = LoggerFactory.getLogger(GuestReviewController.class);

	@Autowired
	GuestReviewService guestReviewService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<GuestReview> getAll() {

		List<GuestReview> guestReviews = guestReviewService.findAll();
		
		return guestReviews;	
	}

	@GetMapping(value = "/{guestReviewId}")
	@ResponseBody
	public GuestReviewDTO getGuestReview(@PathVariable Integer guestReviewId) {
		
		return (guestReviewService.getGuestReviewDTOById(guestReviewId));
	}

 	@RequestMapping(value = "/addGuestReview", method = RequestMethod.POST)
	public ResponseEntity<?> addGuestReview(@RequestBody GuestReviewDTO guestReviewDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = guestReviewService.addGuestReview(guestReviewDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/guestReviews")
	public ResponseEntity<GuestReviewPageDTO> getGuestReviews(GuestReviewSearchDTO guestReviewSearchDTO) {
 
		return guestReviewService.getGuestReviews(guestReviewSearchDTO);
	}	

	@RequestMapping(value = "/updateGuestReview", method = RequestMethod.POST)
	public ResponseEntity<?> updateGuestReview(@RequestBody GuestReviewDTO guestReviewDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = guestReviewService.updateGuestReview(guestReviewDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
