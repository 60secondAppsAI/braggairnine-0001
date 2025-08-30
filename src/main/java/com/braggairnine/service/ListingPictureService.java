package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.ListingPicture;
import com.braggairnine.dto.ListingPictureDTO;
import com.braggairnine.dto.ListingPictureSearchDTO;
import com.braggairnine.dto.ListingPicturePageDTO;
import com.braggairnine.dto.ListingPictureConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ListingPictureService extends GenericService<ListingPicture, Integer> {

	List<ListingPicture> findAll();

	ResultDTO addListingPicture(ListingPictureDTO listingPictureDTO, RequestDTO requestDTO);

	ResultDTO updateListingPicture(ListingPictureDTO listingPictureDTO, RequestDTO requestDTO);

    Page<ListingPicture> getAllListingPictures(Pageable pageable);

    Page<ListingPicture> getAllListingPictures(Specification<ListingPicture> spec, Pageable pageable);

	ResponseEntity<ListingPicturePageDTO> getListingPictures(ListingPictureSearchDTO listingPictureSearchDTO);
	
	List<ListingPictureDTO> convertListingPicturesToListingPictureDTOs(List<ListingPicture> listingPictures, ListingPictureConvertCriteriaDTO convertCriteria);

	ListingPictureDTO getListingPictureDTOById(Integer listingPictureId);



	
}
