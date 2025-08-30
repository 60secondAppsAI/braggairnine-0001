package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.Language;
import com.braggairnine.dto.LanguageDTO;
import com.braggairnine.dto.LanguageSearchDTO;
import com.braggairnine.dto.LanguagePageDTO;
import com.braggairnine.dto.LanguageConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface LanguageService extends GenericService<Language, Integer> {

	List<Language> findAll();

	ResultDTO addLanguage(LanguageDTO languageDTO, RequestDTO requestDTO);

	ResultDTO updateLanguage(LanguageDTO languageDTO, RequestDTO requestDTO);

    Page<Language> getAllLanguages(Pageable pageable);

    Page<Language> getAllLanguages(Specification<Language> spec, Pageable pageable);

	ResponseEntity<LanguagePageDTO> getLanguages(LanguageSearchDTO languageSearchDTO);
	
	List<LanguageDTO> convertLanguagesToLanguageDTOs(List<Language> languages, LanguageConvertCriteriaDTO convertCriteria);

	LanguageDTO getLanguageDTOById(Integer languageId);



	
}
