package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseProfilePictureDTO {

	private Integer ownerId;

	private Integer profilePictureId;

	private Integer profilePictureStatus;
	
	private Integer nextOrPrevious;
}

