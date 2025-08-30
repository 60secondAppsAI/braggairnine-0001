package com.braggairnine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairnine.domain.Calendar;
import com.braggairnine.dto.CalendarDTO;
import com.braggairnine.dto.CalendarSearchDTO;
import com.braggairnine.dto.CalendarPageDTO;
import com.braggairnine.dto.CalendarConvertCriteriaDTO;
import com.braggairnine.service.GenericService;
import com.braggairnine.dto.common.RequestDTO;
import com.braggairnine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CalendarService extends GenericService<Calendar, Integer> {

	List<Calendar> findAll();

	ResultDTO addCalendar(CalendarDTO calendarDTO, RequestDTO requestDTO);

	ResultDTO updateCalendar(CalendarDTO calendarDTO, RequestDTO requestDTO);

    Page<Calendar> getAllCalendars(Pageable pageable);

    Page<Calendar> getAllCalendars(Specification<Calendar> spec, Pageable pageable);

	ResponseEntity<CalendarPageDTO> getCalendars(CalendarSearchDTO calendarSearchDTO);
	
	List<CalendarDTO> convertCalendarsToCalendarDTOs(List<Calendar> calendars, CalendarConvertCriteriaDTO convertCriteria);

	CalendarDTO getCalendarDTOById(Integer calendarId);



	
}
