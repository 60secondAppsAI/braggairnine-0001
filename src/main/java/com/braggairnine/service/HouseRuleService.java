package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.HouseRule;
import com.braggairnine.dto.HouseRuleDTO;
import com.braggairnine.dto.HouseRuleSearchDTO;
import com.braggairnine.dto.HouseRulePageDTO;
import com.braggairnine.dto.HouseRuleConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HouseRuleService extends GenericService<HouseRule, Integer> {

	List<HouseRule> findAll();

	ResultDTO addHouseRule(HouseRuleDTO houseRuleDTO, RequestDTO requestDTO);

	ResultDTO updateHouseRule(HouseRuleDTO houseRuleDTO, RequestDTO requestDTO);

    Page<HouseRule> getAllHouseRules(Pageable pageable);

    Page<HouseRule> getAllHouseRules(Specification<HouseRule> spec, Pageable pageable);

	ResponseEntity<HouseRulePageDTO> getHouseRules(HouseRuleSearchDTO houseRuleSearchDTO);
	
	List<HouseRuleDTO> convertHouseRulesToHouseRuleDTOs(List<HouseRule> houseRules, HouseRuleConvertCriteriaDTO convertCriteria);

	HouseRuleDTO getHouseRuleDTOById(Integer houseRuleId);



	
}
