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

import com.braggairnine.domain.HouseRule;
import com.braggairnine.dto.HouseRuleDTO;
import com.braggairnine.dto.HouseRuleSearchDTO;
import com.braggairnine.dto.HouseRulePageDTO;
import com.braggairnine.service.HouseRuleService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/houseRule")
@RestController
public class HouseRuleController {

	private final static Logger logger = LoggerFactory.getLogger(HouseRuleController.class);

	@Autowired
	HouseRuleService houseRuleService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<HouseRule> getAll() {

		List<HouseRule> houseRules = houseRuleService.findAll();
		
		return houseRules;	
	}

	@GetMapping(value = "/{houseRuleId}")
	@ResponseBody
	public HouseRuleDTO getHouseRule(@PathVariable Integer houseRuleId) {
		
		return (houseRuleService.getHouseRuleDTOById(houseRuleId));
	}

 	@RequestMapping(value = "/addHouseRule", method = RequestMethod.POST)
	public ResponseEntity<?> addHouseRule(@RequestBody HouseRuleDTO houseRuleDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = houseRuleService.addHouseRule(houseRuleDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/houseRules")
	public ResponseEntity<HouseRulePageDTO> getHouseRules(HouseRuleSearchDTO houseRuleSearchDTO) {
 
		return houseRuleService.getHouseRules(houseRuleSearchDTO);
	}	

	@RequestMapping(value = "/updateHouseRule", method = RequestMethod.POST)
	public ResponseEntity<?> updateHouseRule(@RequestBody HouseRuleDTO houseRuleDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = houseRuleService.updateHouseRule(houseRuleDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
