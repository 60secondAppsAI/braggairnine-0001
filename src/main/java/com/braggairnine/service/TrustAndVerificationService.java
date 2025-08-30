package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.TrustAndVerification;
import com.braggairnine.dto.TrustAndVerificationDTO;
import com.braggairnine.dto.TrustAndVerificationSearchDTO;
import com.braggairnine.dto.TrustAndVerificationPageDTO;
import com.braggairnine.dto.TrustAndVerificationConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TrustAndVerificationService extends GenericService<TrustAndVerification, Integer> {

	List<TrustAndVerification> findAll();

	ResultDTO addTrustAndVerification(TrustAndVerificationDTO trustAndVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateTrustAndVerification(TrustAndVerificationDTO trustAndVerificationDTO, RequestDTO requestDTO);

    Page<TrustAndVerification> getAllTrustAndVerifications(Pageable pageable);

    Page<TrustAndVerification> getAllTrustAndVerifications(Specification<TrustAndVerification> spec, Pageable pageable);

	ResponseEntity<TrustAndVerificationPageDTO> getTrustAndVerifications(TrustAndVerificationSearchDTO trustAndVerificationSearchDTO);
	
	List<TrustAndVerificationDTO> convertTrustAndVerificationsToTrustAndVerificationDTOs(List<TrustAndVerification> trustAndVerifications, TrustAndVerificationConvertCriteriaDTO convertCriteria);

	TrustAndVerificationDTO getTrustAndVerificationDTOById(Integer trustAndVerificationId);



	
}
