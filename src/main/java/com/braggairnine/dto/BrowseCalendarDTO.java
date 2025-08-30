package com.braggairnine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCalendarDTO {

	private Integer ownerId;

	private Integer calendarId;

	private Integer calendarStatus;
	
	private Integer nextOrPrevious;
}

