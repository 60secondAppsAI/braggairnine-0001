package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHostReviewDTO {

	private Integer ownerId;

	private Integer hostReviewId;

	private Integer hostReviewStatus;
	
	private Integer nextOrPrevious;
}

