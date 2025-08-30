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
import com.braggairnine.dao.SuperhostStatusDAO;
import com.braggairnine.domain.SuperhostStatus;
import com.braggairnine.dto.SuperhostStatusDTO;
import com.braggairnine.dto.SuperhostStatusSearchDTO;
import com.braggairnine.dto.SuperhostStatusPageDTO;
import com.braggairnine.dto.SuperhostStatusConvertCriteriaDTO;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import com.braggairnine.service.SuperhostStatusService;
import com.braggairnine.util.ControllerUtils;


@Service
public class SuperhostStatusServiceImpl extends GenericServiceImpl<SuperhostStatus, Integer> implements SuperhostStatusService {

    private final static Logger logger = LoggerFactory.getLogger(SuperhostStatusServiceImpl.class);

	@Autowired
	SuperhostStatusDAO superhostStatusDao;

	

	@Override
	public GenericDAO<SuperhostStatus, Integer> getDAO() {
		return (GenericDAO<SuperhostStatus, Integer>) superhostStatusDao;
	}
	
	public List<SuperhostStatus> findAll () {
		List<SuperhostStatus> superhostStatuss = superhostStatusDao.findAll();
		
		return superhostStatuss;	
		
	}

	public ResultDTO addSuperhostStatus(SuperhostStatusDTO superhostStatusDTO, RequestDTO requestDTO) {

		SuperhostStatus superhostStatus = new SuperhostStatus();

		superhostStatus.setSuperhostStatusId(superhostStatusDTO.getSuperhostStatusId());

		superhostStatus.setStatusType(superhostStatusDTO.getStatusType());

		superhostStatus.setStartDate(superhostStatusDTO.getStartDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		superhostStatus = superhostStatusDao.save(superhostStatus);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<SuperhostStatus> getAllSuperhostStatuss(Pageable pageable) {
		return superhostStatusDao.findAll(pageable);
	}

	public Page<SuperhostStatus> getAllSuperhostStatuss(Specification<SuperhostStatus> spec, Pageable pageable) {
		return superhostStatusDao.findAll(spec, pageable);
	}

	public ResponseEntity<SuperhostStatusPageDTO> getSuperhostStatuss(SuperhostStatusSearchDTO superhostStatusSearchDTO) {
	
			Integer superhostStatusId = superhostStatusSearchDTO.getSuperhostStatusId(); 
 			String statusType = superhostStatusSearchDTO.getStatusType(); 
 			Date startDate = superhostStatusSearchDTO.getStartDate();
 			String sortBy = superhostStatusSearchDTO.getSortBy();
			String sortOrder = superhostStatusSearchDTO.getSortOrder();
			String searchQuery = superhostStatusSearchDTO.getSearchQuery();
			Integer page = superhostStatusSearchDTO.getPage();
			Integer size = superhostStatusSearchDTO.getSize();

	        Specification<SuperhostStatus> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, superhostStatusId, "superhostStatusId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, statusType, "statusType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, startDate, "startDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("statusType")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<SuperhostStatus> superhostStatuss = this.getAllSuperhostStatuss(spec, pageable);
		
		//System.out.println(String.valueOf(superhostStatuss.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(superhostStatuss.getTotalPages()));
		
		List<SuperhostStatus> superhostStatussList = superhostStatuss.getContent();
		
		SuperhostStatusConvertCriteriaDTO convertCriteria = new SuperhostStatusConvertCriteriaDTO();
		List<SuperhostStatusDTO> superhostStatusDTOs = this.convertSuperhostStatussToSuperhostStatusDTOs(superhostStatussList,convertCriteria);
		
		SuperhostStatusPageDTO superhostStatusPageDTO = new SuperhostStatusPageDTO();
		superhostStatusPageDTO.setSuperhostStatuss(superhostStatusDTOs);
		superhostStatusPageDTO.setTotalElements(superhostStatuss.getTotalElements());
		return ResponseEntity.ok(superhostStatusPageDTO);
	}

	public List<SuperhostStatusDTO> convertSuperhostStatussToSuperhostStatusDTOs(List<SuperhostStatus> superhostStatuss, SuperhostStatusConvertCriteriaDTO convertCriteria) {
		
		List<SuperhostStatusDTO> superhostStatusDTOs = new ArrayList<SuperhostStatusDTO>();
		
		for (SuperhostStatus superhostStatus : superhostStatuss) {
			superhostStatusDTOs.add(convertSuperhostStatusToSuperhostStatusDTO(superhostStatus,convertCriteria));
		}
		
		return superhostStatusDTOs;

	}
	
	public SuperhostStatusDTO convertSuperhostStatusToSuperhostStatusDTO(SuperhostStatus superhostStatus, SuperhostStatusConvertCriteriaDTO convertCriteria) {
		
		SuperhostStatusDTO superhostStatusDTO = new SuperhostStatusDTO();

		superhostStatusDTO.setSuperhostStatusId(superhostStatus.getSuperhostStatusId());

		superhostStatusDTO.setStatusType(superhostStatus.getStatusType());

		superhostStatusDTO.setStartDate(superhostStatus.getStartDate());
		
		return superhostStatusDTO;
	}

	public ResultDTO updateSuperhostStatus(SuperhostStatusDTO superhostStatusDTO, RequestDTO requestDTO) {
		
		SuperhostStatus superhostStatus = superhostStatusDao.getById(superhostStatusDTO.getSuperhostStatusId());
		
		superhostStatus.setSuperhostStatusId(ControllerUtils.setValue(superhostStatus.getSuperhostStatusId(), superhostStatusDTO.getSuperhostStatusId()));
		
		superhostStatus.setStatusType(ControllerUtils.setValue(superhostStatus.getStatusType(), superhostStatusDTO.getStatusType()));
		
		superhostStatus.setStartDate(ControllerUtils.setValue(superhostStatus.getStartDate(), superhostStatusDTO.getStartDate()));

        superhostStatus = superhostStatusDao.save(superhostStatus);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SuperhostStatusDTO getSuperhostStatusDTOById(Integer superhostStatusId) {
	
		SuperhostStatus superhostStatus = superhostStatusDao.getById(superhostStatusId);
		
		SuperhostStatusConvertCriteriaDTO convertCriteria = new SuperhostStatusConvertCriteriaDTO();
		return(this.convertSuperhostStatusToSuperhostStatusDTO(superhostStatus,convertCriteria));
	}

}
