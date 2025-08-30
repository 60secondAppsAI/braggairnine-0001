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

import com.braggairnine.domain.SuperhostStatus;
import com.braggairnine.dto.SuperhostStatusDTO;
import com.braggairnine.dto.SuperhostStatusSearchDTO;
import com.braggairnine.dto.SuperhostStatusPageDTO;
import com.braggairnine.service.SuperhostStatusService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/superhostStatus")
@RestController
public class SuperhostStatusController {

	private final static Logger logger = LoggerFactory.getLogger(SuperhostStatusController.class);

	@Autowired
	SuperhostStatusService superhostStatusService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<SuperhostStatus> getAll() {

		List<SuperhostStatus> superhostStatuss = superhostStatusService.findAll();
		
		return superhostStatuss;	
	}

	@GetMapping(value = "/{superhostStatusId}")
	@ResponseBody
	public SuperhostStatusDTO getSuperhostStatus(@PathVariable Integer superhostStatusId) {
		
		return (superhostStatusService.getSuperhostStatusDTOById(superhostStatusId));
	}

 	@RequestMapping(value = "/addSuperhostStatus", method = RequestMethod.POST)
	public ResponseEntity<?> addSuperhostStatus(@RequestBody SuperhostStatusDTO superhostStatusDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = superhostStatusService.addSuperhostStatus(superhostStatusDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/superhostStatuss")
	public ResponseEntity<SuperhostStatusPageDTO> getSuperhostStatuss(SuperhostStatusSearchDTO superhostStatusSearchDTO) {
 
		return superhostStatusService.getSuperhostStatuss(superhostStatusSearchDTO);
	}	

	@RequestMapping(value = "/updateSuperhostStatus", method = RequestMethod.POST)
	public ResponseEntity<?> updateSuperhostStatus(@RequestBody SuperhostStatusDTO superhostStatusDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = superhostStatusService.updateSuperhostStatus(superhostStatusDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
