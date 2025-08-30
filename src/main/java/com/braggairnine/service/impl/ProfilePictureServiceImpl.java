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
import com.braggairnine.dao.ProfilePictureDAO;
import com.braggairnine.domain.ProfilePicture;
import com.braggairnine.dto.ProfilePictureDTO;
import com.braggairnine.dto.ProfilePictureSearchDTO;
import com.braggairnine.dto.ProfilePicturePageDTO;
import com.braggairnine.dto.ProfilePictureConvertCriteriaDTO;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import com.braggairnine.service.ProfilePictureService;
import com.braggairnine.util.ControllerUtils;


@Service
public class ProfilePictureServiceImpl extends GenericServiceImpl<ProfilePicture, Integer> implements ProfilePictureService {

    private final static Logger logger = LoggerFactory.getLogger(ProfilePictureServiceImpl.class);

	@Autowired
	ProfilePictureDAO profilePictureDao;

	

	@Override
	public GenericDAO<ProfilePicture, Integer> getDAO() {
		return (GenericDAO<ProfilePicture, Integer>) profilePictureDao;
	}
	
	public List<ProfilePicture> findAll () {
		List<ProfilePicture> profilePictures = profilePictureDao.findAll();
		
		return profilePictures;	
		
	}

	public ResultDTO addProfilePicture(ProfilePictureDTO profilePictureDTO, RequestDTO requestDTO) {

		ProfilePicture profilePicture = new ProfilePicture();

		profilePicture.setProfilePictureId(profilePictureDTO.getProfilePictureId());

		profilePicture.setImageUrl(profilePictureDTO.getImageUrl());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		profilePicture = profilePictureDao.save(profilePicture);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ProfilePicture> getAllProfilePictures(Pageable pageable) {
		return profilePictureDao.findAll(pageable);
	}

	public Page<ProfilePicture> getAllProfilePictures(Specification<ProfilePicture> spec, Pageable pageable) {
		return profilePictureDao.findAll(spec, pageable);
	}

	public ResponseEntity<ProfilePicturePageDTO> getProfilePictures(ProfilePictureSearchDTO profilePictureSearchDTO) {
	
			Integer profilePictureId = profilePictureSearchDTO.getProfilePictureId(); 
 			String imageUrl = profilePictureSearchDTO.getImageUrl(); 
 			String sortBy = profilePictureSearchDTO.getSortBy();
			String sortOrder = profilePictureSearchDTO.getSortOrder();
			String searchQuery = profilePictureSearchDTO.getSearchQuery();
			Integer page = profilePictureSearchDTO.getPage();
			Integer size = profilePictureSearchDTO.getSize();

	        Specification<ProfilePicture> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, profilePictureId, "profilePictureId"); 
			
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

		Page<ProfilePicture> profilePictures = this.getAllProfilePictures(spec, pageable);
		
		//System.out.println(String.valueOf(profilePictures.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(profilePictures.getTotalPages()));
		
		List<ProfilePicture> profilePicturesList = profilePictures.getContent();
		
		ProfilePictureConvertCriteriaDTO convertCriteria = new ProfilePictureConvertCriteriaDTO();
		List<ProfilePictureDTO> profilePictureDTOs = this.convertProfilePicturesToProfilePictureDTOs(profilePicturesList,convertCriteria);
		
		ProfilePicturePageDTO profilePicturePageDTO = new ProfilePicturePageDTO();
		profilePicturePageDTO.setProfilePictures(profilePictureDTOs);
		profilePicturePageDTO.setTotalElements(profilePictures.getTotalElements());
		return ResponseEntity.ok(profilePicturePageDTO);
	}

	public List<ProfilePictureDTO> convertProfilePicturesToProfilePictureDTOs(List<ProfilePicture> profilePictures, ProfilePictureConvertCriteriaDTO convertCriteria) {
		
		List<ProfilePictureDTO> profilePictureDTOs = new ArrayList<ProfilePictureDTO>();
		
		for (ProfilePicture profilePicture : profilePictures) {
			profilePictureDTOs.add(convertProfilePictureToProfilePictureDTO(profilePicture,convertCriteria));
		}
		
		return profilePictureDTOs;

	}
	
	public ProfilePictureDTO convertProfilePictureToProfilePictureDTO(ProfilePicture profilePicture, ProfilePictureConvertCriteriaDTO convertCriteria) {
		
		ProfilePictureDTO profilePictureDTO = new ProfilePictureDTO();

		profilePictureDTO.setProfilePictureId(profilePicture.getProfilePictureId());

		profilePictureDTO.setImageUrl(profilePicture.getImageUrl());
		
		return profilePictureDTO;
	}

	public ResultDTO updateProfilePicture(ProfilePictureDTO profilePictureDTO, RequestDTO requestDTO) {
		
		ProfilePicture profilePicture = profilePictureDao.getById(profilePictureDTO.getProfilePictureId());
		
		profilePicture.setProfilePictureId(ControllerUtils.setValue(profilePicture.getProfilePictureId(), profilePictureDTO.getProfilePictureId()));
		
		profilePicture.setImageUrl(ControllerUtils.setValue(profilePicture.getImageUrl(), profilePictureDTO.getImageUrl()));

        profilePicture = profilePictureDao.save(profilePicture);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ProfilePictureDTO getProfilePictureDTOById(Integer profilePictureId) {
	
		ProfilePicture profilePicture = profilePictureDao.getById(profilePictureId);
		
		ProfilePictureConvertCriteriaDTO convertCriteria = new ProfilePictureConvertCriteriaDTO();
		return(this.convertProfilePictureToProfilePictureDTO(profilePicture,convertCriteria));
	}

}
