package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseLanguageDTO {

	private Integer ownerId;

	private Integer languageId;

	private Integer languageStatus;
	
	private Integer nextOrPrevious;
}

