package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTrustAndVerificationDTO {

	private Integer ownerId;

	private Integer trustAndVerificationId;

	private Integer trustAndVerificationStatus;
	
	private Integer nextOrPrevious;
}

