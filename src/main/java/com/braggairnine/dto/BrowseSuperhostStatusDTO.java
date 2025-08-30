package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseSuperhostStatusDTO {

	private Integer ownerId;

	private Integer superhostStatusId;

	private Integer superhostStatusStatus;
	
	private Integer nextOrPrevious;
}

