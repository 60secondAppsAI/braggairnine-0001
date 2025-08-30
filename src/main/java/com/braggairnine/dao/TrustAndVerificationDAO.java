package com.braggairnine.dao;

import java.util.List;
import java.util.Date;

import com.braggairnine.dao.GenericDAO;
import com.braggairnine.domain.TrustAndVerification;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface TrustAndVerificationDAO extends GenericDAO<TrustAndVerification, Integer> {
  
	List<TrustAndVerification> findAll();
	


}

