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
import com.braggairnine.dao.ListingPictureDAO;
import com.braggairnine.domain.ListingPicture;
import com.braggairnine.dto.ListingPictureDTO;
import com.braggairnine.dto.ListingPictureSearchDTO;
import com.braggairnine.dto.ListingPicturePageDTO;
import com.braggairnine.dto.ListingPictureConvertCriteriaDTO;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import com.braggairnine.service.ListingPictureService;
import com.braggairnine.util.ControllerUtils;


@Service
public class ListingPictureServiceImpl extends GenericServiceImpl<ListingPicture, Integer> implements ListingPictureService {

    private final static Logger logger = LoggerFactory.getLogger(ListingPictureServiceImpl.class);

	@Autowired
	ListingPictureDAO listingPictureDao;

	

	@Override
	public GenericDAO<ListingPicture, Integer> getDAO() {
		return (GenericDAO<ListingPicture, Integer>) listingPictureDao;
	}
	
	public List<ListingPicture> findAll () {
		List<ListingPicture> listingPictures = listingPictureDao.findAll();
		
		return listingPictures;	
		
	}

	public ResultDTO addListingPicture(ListingPictureDTO listingPictureDTO, RequestDTO requestDTO) {

		ListingPicture listingPicture = new ListingPicture();

		listingPicture.setListingPictureId(listingPictureDTO.getListingPictureId());

		listingPicture.setImageUrl(listingPictureDTO.getImageUrl());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		listingPicture = listingPictureDao.save(listingPicture);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ListingPicture> getAllListingPictures(Pageable pageable) {
		return listingPictureDao.findAll(pageable);
	}

	public Page<ListingPicture> getAllListingPictures(Specification<ListingPicture> spec, Pageable pageable) {
		return listingPictureDao.findAll(spec, pageable);
	}

	public ResponseEntity<ListingPicturePageDTO> getListingPictures(ListingPictureSearchDTO listingPictureSearchDTO) {
	
			Integer listingPictureId = listingPictureSearchDTO.getListingPictureId(); 
 			String imageUrl = listingPictureSearchDTO.getImageUrl(); 
 			String sortBy = listingPictureSearchDTO.getSortBy();
			String sortOrder = listingPictureSearchDTO.getSortOrder();
			String searchQuery = listingPictureSearchDTO.getSearchQuery();
			Integer page = listingPictureSearchDTO.getPage();
			Integer size = listingPictureSearchDTO.getSize();

	        Specification<ListingPicture> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, listingPictureId, "listingPictureId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, imageUrl, "imageUrl"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("imageUrl")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ListingPicture> listingPictures = this.getAllListingPictures(spec, pageable);
		
		//System.out.println(String.valueOf(listingPictures.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(listingPictures.getTotalPages()));
		
		List<ListingPicture> listingPicturesList = listingPictures.getContent();
		
		ListingPictureConvertCriteriaDTO convertCriteria = new ListingPictureConvertCriteriaDTO();
		List<ListingPictureDTO> listingPictureDTOs = this.convertListingPicturesToListingPictureDTOs(listingPicturesList,convertCriteria);
		
		ListingPicturePageDTO listingPicturePageDTO = new ListingPicturePageDTO();
		listingPicturePageDTO.setListingPictures(listingPictureDTOs);
		listingPicturePageDTO.setTotalElements(listingPictures.getTotalElements());
		return ResponseEntity.ok(listingPicturePageDTO);
	}

	public List<ListingPictureDTO> convertListingPicturesToListingPictureDTOs(List<ListingPicture> listingPictures, ListingPictureConvertCriteriaDTO convertCriteria) {
		
		List<ListingPictureDTO> listingPictureDTOs = new ArrayList<ListingPictureDTO>();
		
		for (ListingPicture listingPicture : listingPictures) {
			listingPictureDTOs.add(convertListingPictureToListingPictureDTO(listingPicture,convertCriteria));
		}
		
		return listingPictureDTOs;

	}
	
	public ListingPictureDTO convertListingPictureToListingPictureDTO(ListingPicture listingPicture, ListingPictureConvertCriteriaDTO convertCriteria) {
		
		ListingPictureDTO listingPictureDTO = new ListingPictureDTO();

		listingPictureDTO.setListingPictureId(listingPicture.getListingPictureId());

		listingPictureDTO.setImageUrl(listingPicture.getImageUrl());
		
		return listingPictureDTO;
	}

	public ResultDTO updateListingPicture(ListingPictureDTO listingPictureDTO, RequestDTO requestDTO) {
		
		ListingPicture listingPicture = listingPictureDao.getById(listingPictureDTO.getListingPictureId());
		
		listingPicture.setListingPictureId(ControllerUtils.setValue(listingPicture.getListingPictureId(), listingPictureDTO.getListingPictureId()));
		
		listingPicture.setImageUrl(ControllerUtils.setValue(listingPicture.getImageUrl(), listingPictureDTO.getImageUrl()));

        listingPicture = listingPictureDao.save(listingPicture);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ListingPictureDTO getListingPictureDTOById(Integer listingPictureId) {
	
		ListingPicture listingPicture = listingPictureDao.getById(listingPictureId);
		
		ListingPictureConvertCriteriaDTO convertCriteria = new ListingPictureConvertCriteriaDTO();
		return(this.convertListingPictureToListingPictureDTO(listingPicture,convertCriteria));
	}

}
