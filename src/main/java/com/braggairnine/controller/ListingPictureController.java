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

import com.braggairnine.domain.ListingPicture;
import com.braggairnine.dto.ListingPictureDTO;
import com.braggairnine.dto.ListingPictureSearchDTO;
import com.braggairnine.dto.ListingPicturePageDTO;
import com.braggairnine.service.ListingPictureService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/listingPicture")
@RestController
public class ListingPictureController {

	private final static Logger logger = LoggerFactory.getLogger(ListingPictureController.class);

	@Autowired
	ListingPictureService listingPictureService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ListingPicture> getAll() {

		List<ListingPicture> listingPictures = listingPictureService.findAll();
		
		return listingPictures;	
	}

	@GetMapping(value = "/{listingPictureId}")
	@ResponseBody
	public ListingPictureDTO getListingPicture(@PathVariable Integer listingPictureId) {
		
		return (listingPictureService.getListingPictureDTOById(listingPictureId));
	}

 	@RequestMapping(value = "/addListingPicture", method = RequestMethod.POST)
	public ResponseEntity<?> addListingPicture(@RequestBody ListingPictureDTO listingPictureDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingPictureService.addListingPicture(listingPictureDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/listingPictures")
	public ResponseEntity<ListingPicturePageDTO> getListingPictures(ListingPictureSearchDTO listingPictureSearchDTO) {
 
		return listingPictureService.getListingPictures(listingPictureSearchDTO);
	}	

	@RequestMapping(value = "/updateListingPicture", method = RequestMethod.POST)
	public ResponseEntity<?> updateListingPicture(@RequestBody ListingPictureDTO listingPictureDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingPictureService.updateListingPicture(listingPictureDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
