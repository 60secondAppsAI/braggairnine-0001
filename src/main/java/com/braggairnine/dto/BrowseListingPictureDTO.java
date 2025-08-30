package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseListingPictureDTO {

	private Integer ownerId;

	private Integer listingPictureId;

	private Integer listingPictureStatus;
	
	private Integer nextOrPrevious;
}

