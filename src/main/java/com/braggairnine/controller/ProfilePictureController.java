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

import com.braggairnine.domain.ProfilePicture;
import com.braggairnine.dto.ProfilePictureDTO;
import com.braggairnine.dto.ProfilePictureSearchDTO;
import com.braggairnine.dto.ProfilePicturePageDTO;
import com.braggairnine.service.ProfilePictureService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/profilePicture")
@RestController
public class ProfilePictureController {

	private final static Logger logger = LoggerFactory.getLogger(ProfilePictureController.class);

	@Autowired
	ProfilePictureService profilePictureService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ProfilePicture> getAll() {

		List<ProfilePicture> profilePictures = profilePictureService.findAll();
		
		return profilePictures;	
	}

	@GetMapping(value = "/{profilePictureId}")
	@ResponseBody
	public ProfilePictureDTO getProfilePicture(@PathVariable Integer profilePictureId) {
		
		return (profilePictureService.getProfilePictureDTOById(profilePictureId));
	}

 	@RequestMapping(value = "/addProfilePicture", method = RequestMethod.POST)
	public ResponseEntity<?> addProfilePicture(@RequestBody ProfilePictureDTO profilePictureDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = profilePictureService.addProfilePicture(profilePictureDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/profilePictures")
	public ResponseEntity<ProfilePicturePageDTO> getProfilePictures(ProfilePictureSearchDTO profilePictureSearchDTO) {
 
		return profilePictureService.getProfilePictures(profilePictureSearchDTO);
	}	

	@RequestMapping(value = "/updateProfilePicture", method = RequestMethod.POST)
	public ResponseEntity<?> updateProfilePicture(@RequestBody ProfilePictureDTO profilePictureDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = profilePictureService.updateProfilePicture(profilePictureDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
