package com.braggairnine.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.braggairnine.dao.GenericDAO;
import com.braggairnine.service.GenericService;
import com.braggairnine.service.impl.GenericServiceImpl;
import com.braggairnine.dao.TrustAndVerificationDAO;
import com.braggairnine.domain.TrustAndVerification;
import com.braggairnine.dto.TrustAndVerificationDTO;
import com.braggairnine.dto.TrustAndVerificationSearchDTO;
import com.braggairnine.dto.TrustAndVerificationPageDTO;
import com.braggairnine.dto.TrustAndVerificationConvertCriteriaDTO;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import com.braggairnine.service.TrustAndVerificationService;
import com.braggairnine.util.ControllerUtils;


@Service
public class TrustAndVerificationServiceImpl extends GenericServiceImpl<TrustAndVerification, Integer> implements TrustAndVerificationService {

    private final static Logger logger = LoggerFactory.getLogger(TrustAndVerificationServiceImpl.class);

	@Autowired
	TrustAndVerificationDAO trustAndVerificationDao;

	

	@Override
	public GenericDAO<TrustAndVerification, Integer> getDAO() {
		return (GenericDAO<TrustAndVerification, Integer>) trustAndVerificationDao;
	}
	
	public List<TrustAndVerification> findAll () {
		List<TrustAndVerification> trustAndVerifications = trustAndVerificationDao.findAll();
		
		return trustAndVerifications;	
		
	}

	public ResultDTO addTrustAndVerification(TrustAndVerificationDTO trustAndVerificationDTO, RequestDTO requestDTO) {

		TrustAndVerification trustAndVerification = new TrustAndVerification();

		trustAndVerification.setTrustAndVerificationId(trustAndVerificationDTO.getTrustAndVerificationId());

		trustAndVerification.setVerificationType(trustAndVerificationDTO.getVerificationType());

		trustAndVerification.setStatus(trustAndVerificationDTO.getStatus());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		trustAndVerification = trustAndVerificationDao.save(trustAndVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<TrustAndVerification> getAllTrustAndVerifications(Pageable pageable) {
		return trustAndVerificationDao.findAll(pageable);
	}

	public Page<TrustAndVerification> getAllTrustAndVerifications(Specification<TrustAndVerification> spec, Pageable pageable) {
		return trustAndVerificationDao.findAll(spec, pageable);
	}

	public ResponseEntity<TrustAndVerificationPageDTO> getTrustAndVerifications(TrustAndVerificationSearchDTO trustAndVerificationSearchDTO) {
	
			Integer trustAndVerificationId = trustAndVerificationSearchDTO.getTrustAndVerificationId(); 
 			String verificationType = trustAndVerificationSearchDTO.getVerificationType(); 
 			String status = trustAndVerificationSearchDTO.getStatus(); 
 			String sortBy = trustAndVerificationSearchDTO.getSortBy();
			String sortOrder = trustAndVerificationSearchDTO.getSortOrder();
			String searchQuery = trustAndVerificationSearchDTO.getSearchQuery();
			Integer page = trustAndVerificationSearchDTO.getPage();
			Integer size = trustAndVerificationSearchDTO.getSize();

	        Specification<TrustAndVerification> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, trustAndVerificationId, "trustAndVerificationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, verificationType, "verificationType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("verificationType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<TrustAndVerification> trustAndVerifications = this.getAllTrustAndVerifications(spec, pageable);
		
		//System.out.println(String.valueOf(trustAndVerifications.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(trustAndVerifications.getTotalPages()));
		
		List<TrustAndVerification> trustAndVerificationsList = trustAndVerifications.getContent();
		
		TrustAndVerificationConvertCriteriaDTO convertCriteria = new TrustAndVerificationConvertCriteriaDTO();
		List<TrustAndVerificationDTO> trustAndVerificationDTOs = this.convertTrustAndVerificationsToTrustAndVerificationDTOs(trustAndVerificationsList,convertCriteria);
		
		TrustAndVerificationPageDTO trustAndVerificationPageDTO = new TrustAndVerificationPageDTO();
		trustAndVerificationPageDTO.setTrustAndVerifications(trustAndVerificationDTOs);
		trustAndVerificationPageDTO.setTotalElements(trustAndVerifications.getTotalElements());
		return ResponseEntity.ok(trustAndVerificationPageDTO);
	}

	public List<TrustAndVerificationDTO> convertTrustAndVerificationsToTrustAndVerificationDTOs(List<TrustAndVerification> trustAndVerifications, TrustAndVerificationConvertCriteriaDTO convertCriteria) {
		
		List<TrustAndVerificationDTO> trustAndVerificationDTOs = new ArrayList<TrustAndVerificationDTO>();
		
		for (TrustAndVerification trustAndVerification : trustAndVerifications) {
			trustAndVerificationDTOs.add(convertTrustAndVerificationToTrustAndVerificationDTO(trustAndVerification,convertCriteria));
		}
		
		return trustAndVerificationDTOs;

	}
	
	public TrustAndVerificationDTO convertTrustAndVerificationToTrustAndVerificationDTO(TrustAndVerification trustAndVerification, TrustAndVerificationConvertCriteriaDTO convertCriteria) {
		
		TrustAndVerificationDTO trustAndVerificationDTO = new TrustAndVerificationDTO();

		trustAndVerificationDTO.setTrustAndVerificationId(trustAndVerification.getTrustAndVerificationId());

		trustAndVerificationDTO.setVerificationType(trustAndVerification.getVerificationType());

		trustAndVerificationDTO.setStatus(trustAndVerification.getStatus());
		
		return trustAndVerificationDTO;
	}

	public ResultDTO updateTrustAndVerification(TrustAndVerificationDTO trustAndVerificationDTO, RequestDTO requestDTO) {
		
		TrustAndVerification trustAndVerification = trustAndVerificationDao.getById(trustAndVerificationDTO.getTrustAndVerificationId());
		
		trustAndVerification.setTrustAndVerificationId(ControllerUtils.setValue(trustAndVerification.getTrustAndVerificationId(), trustAndVerificationDTO.getTrustAndVerificationId()));
		
		trustAndVerification.setVerificationType(ControllerUtils.setValue(trustAndVerification.getVerificationType(), trustAndVerificationDTO.getVerificationType()));
		
		trustAndVerification.setStatus(ControllerUtils.setValue(trustAndVerification.getStatus(), trustAndVerificationDTO.getStatus()));

        trustAndVerification = trustAndVerificationDao.save(trustAndVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TrustAndVerificationDTO getTrustAndVerificationDTOById(Integer trustAndVerificationId) {
	
		TrustAndVerification trustAndVerification = trustAndVerificationDao.getById(trustAndVerificationId);
		
		TrustAndVerificationConvertCriteriaDTO convertCriteria = new TrustAndVerificationConvertCriteriaDTO();
		return(this.convertTrustAndVerificationToTrustAndVerificationDTO(trustAndVerification,convertCriteria));
	}

}
