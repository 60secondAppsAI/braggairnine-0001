package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.PropertyType;
import com.braggairnine.dto.PropertyTypeDTO;
import com.braggairnine.dto.PropertyTypeSearchDTO;
import com.braggairnine.dto.PropertyTypePageDTO;
import com.braggairnine.dto.PropertyTypeConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyTypeService extends GenericService<PropertyType, Integer> {

	List<PropertyType> findAll();

	ResultDTO addPropertyType(PropertyTypeDTO propertyTypeDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyType(PropertyTypeDTO propertyTypeDTO, RequestDTO requestDTO);

    Page<PropertyType> getAllPropertyTypes(Pageable pageable);

    Page<PropertyType> getAllPropertyTypes(Specification<PropertyType> spec, Pageable pageable);

	ResponseEntity<PropertyTypePageDTO> getPropertyTypes(PropertyTypeSearchDTO propertyTypeSearchDTO);
	
	List<PropertyTypeDTO> convertPropertyTypesToPropertyTypeDTOs(List<PropertyType> propertyTypes, PropertyTypeConvertCriteriaDTO convertCriteria);

	PropertyTypeDTO getPropertyTypeDTOById(Integer propertyTypeId);



	
}
