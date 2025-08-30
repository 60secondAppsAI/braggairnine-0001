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

import com.braggairnine.domain.TrustAndVerification;
import com.braggairnine.dto.TrustAndVerificationDTO;
import com.braggairnine.dto.TrustAndVerificationSearchDTO;
import com.braggairnine.dto.TrustAndVerificationPageDTO;
import com.braggairnine.service.TrustAndVerificationService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/trustAndVerification")
@RestController
public class TrustAndVerificationController {

	private final static Logger logger = LoggerFactory.getLogger(TrustAndVerificationController.class);

	@Autowired
	TrustAndVerificationService trustAndVerificationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<TrustAndVerification> getAll() {

		List<TrustAndVerification> trustAndVerifications = trustAndVerificationService.findAll();
		
		return trustAndVerifications;	
	}

	@GetMapping(value = "/{trustAndVerificationId}")
	@ResponseBody
	public TrustAndVerificationDTO getTrustAndVerification(@PathVariable Integer trustAndVerificationId) {
		
		return (trustAndVerificationService.getTrustAndVerificationDTOById(trustAndVerificationId));
	}

 	@RequestMapping(value = "/addTrustAndVerification", method = RequestMethod.POST)
	public ResponseEntity<?> addTrustAndVerification(@RequestBody TrustAndVerificationDTO trustAndVerificationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = trustAndVerificationService.addTrustAndVerification(trustAndVerificationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/trustAndVerifications")
	public ResponseEntity<TrustAndVerificationPageDTO> getTrustAndVerifications(TrustAndVerificationSearchDTO trustAndVerificationSearchDTO) {
 
		return trustAndVerificationService.getTrustAndVerifications(trustAndVerificationSearchDTO);
	}	

	@RequestMapping(value = "/updateTrustAndVerification", method = RequestMethod.POST)
	public ResponseEntity<?> updateTrustAndVerification(@RequestBody TrustAndVerificationDTO trustAndVerificationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = trustAndVerificationService.updateTrustAndVerification(trustAndVerificationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
