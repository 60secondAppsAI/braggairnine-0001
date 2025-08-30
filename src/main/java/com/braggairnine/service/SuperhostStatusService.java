package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.SuperhostStatus;
import com.braggairnine.dto.SuperhostStatusDTO;
import com.braggairnine.dto.SuperhostStatusSearchDTO;
import com.braggairnine.dto.SuperhostStatusPageDTO;
import com.braggairnine.dto.SuperhostStatusConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SuperhostStatusService extends GenericService<SuperhostStatus, Integer> {

	List<SuperhostStatus> findAll();

	ResultDTO addSuperhostStatus(SuperhostStatusDTO superhostStatusDTO, RequestDTO requestDTO);

	ResultDTO updateSuperhostStatus(SuperhostStatusDTO superhostStatusDTO, RequestDTO requestDTO);

    Page<SuperhostStatus> getAllSuperhostStatuss(Pageable pageable);

    Page<SuperhostStatus> getAllSuperhostStatuss(Specification<SuperhostStatus> spec, Pageable pageable);

	ResponseEntity<SuperhostStatusPageDTO> getSuperhostStatuss(SuperhostStatusSearchDTO superhostStatusSearchDTO);
	
	List<SuperhostStatusDTO> convertSuperhostStatussToSuperhostStatusDTOs(List<SuperhostStatus> superhostStatuss, SuperhostStatusConvertCriteriaDTO convertCriteria);

	SuperhostStatusDTO getSuperhostStatusDTOById(Integer superhostStatusId);



	
}
