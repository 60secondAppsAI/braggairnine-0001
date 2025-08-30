package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.ProfilePicture;
import com.braggairnine.dto.ProfilePictureDTO;
import com.braggairnine.dto.ProfilePictureSearchDTO;
import com.braggairnine.dto.ProfilePicturePageDTO;
import com.braggairnine.dto.ProfilePictureConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProfilePictureService extends GenericService<ProfilePicture, Integer> {

	List<ProfilePicture> findAll();

	ResultDTO addProfilePicture(ProfilePictureDTO profilePictureDTO, RequestDTO requestDTO);

	ResultDTO updateProfilePicture(ProfilePictureDTO profilePictureDTO, RequestDTO requestDTO);

    Page<ProfilePicture> getAllProfilePictures(Pageable pageable);

    Page<ProfilePicture> getAllProfilePictures(Specification<ProfilePicture> spec, Pageable pageable);

	ResponseEntity<ProfilePicturePageDTO> getProfilePictures(ProfilePictureSearchDTO profilePictureSearchDTO);
	
	List<ProfilePictureDTO> convertProfilePicturesToProfilePictureDTOs(List<ProfilePicture> profilePictures, ProfilePictureConvertCriteriaDTO convertCriteria);

	ProfilePictureDTO getProfilePictureDTOById(Integer profilePictureId);



	
}
