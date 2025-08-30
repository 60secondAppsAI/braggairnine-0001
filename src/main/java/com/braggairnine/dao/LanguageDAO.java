package com.braggairnine.dao;

import java.util.List;
import java.util.Date;

import com.braggairnine.dao.GenericDAO;
import com.braggairnine.domain.Language;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface LanguageDAO extends GenericDAO<Language, Integer> {
  
	List<Language> findAll();
	


}

