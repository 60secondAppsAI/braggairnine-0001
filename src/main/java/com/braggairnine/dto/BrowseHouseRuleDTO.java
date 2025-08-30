package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHouseRuleDTO {

	private Integer ownerId;

	private Integer houseRuleId;

	private Integer houseRuleStatus;
	
	private Integer nextOrPrevious;
}

