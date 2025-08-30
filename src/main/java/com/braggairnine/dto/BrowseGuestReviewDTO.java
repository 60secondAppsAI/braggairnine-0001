package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseGuestReviewDTO {

	private Integer ownerId;

	private Integer guestReviewId;

	private Integer guestReviewStatus;
	
	private Integer nextOrPrevious;
}

