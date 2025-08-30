package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.Favorite;
import com.braggairnine.dto.FavoriteDTO;
import com.braggairnine.dto.FavoriteSearchDTO;
import com.braggairnine.dto.FavoritePageDTO;
import com.braggairnine.dto.FavoriteConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FavoriteService extends GenericService<Favorite, Integer> {

	List<Favorite> findAll();

	ResultDTO addFavorite(FavoriteDTO favoriteDTO, RequestDTO requestDTO);

	ResultDTO updateFavorite(FavoriteDTO favoriteDTO, RequestDTO requestDTO);

    Page<Favorite> getAllFavorites(Pageable pageable);

    Page<Favorite> getAllFavorites(Specification<Favorite> spec, Pageable pageable);

	ResponseEntity<FavoritePageDTO> getFavorites(FavoriteSearchDTO favoriteSearchDTO);
	
	List<FavoriteDTO> convertFavoritesToFavoriteDTOs(List<Favorite> favorites, FavoriteConvertCriteriaDTO convertCriteria);

	FavoriteDTO getFavoriteDTOById(Integer favoriteId);



	
}
