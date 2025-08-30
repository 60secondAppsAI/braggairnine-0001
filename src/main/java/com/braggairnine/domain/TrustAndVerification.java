package com.braggairnine.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="trust_and_verifications")
@Getter @Setter @NoArgsConstructor
public class TrustAndVerification {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="trust_and_verification_id")
	private Integer trustAndVerificationId;
    
  	@Column(name="verification_type")
	private String verificationType;
    
  	@Column(name="status")
	private String status;
    

}
