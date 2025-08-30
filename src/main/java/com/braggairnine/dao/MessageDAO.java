package com.braggairnine.dao;

import java.util.List;
import java.util.Date;

import com.braggairnine.dao.GenericDAO;
import com.braggairnine.domain.Message;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	


}

