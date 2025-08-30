package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyTypeDTO {

	private Integer ownerId;

	private Integer propertyTypeId;

	private Integer propertyTypeStatus;
	
	private Integer nextOrPrevious;
}

