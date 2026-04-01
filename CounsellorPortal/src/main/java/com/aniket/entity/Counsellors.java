package com.aniket.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Counsellor_tbl")
public class Counsellors {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer Counsellor_Id;
	
	private String Counsellor_Name;
	
	@Column(unique=true, nullable=true)
	private String email;
	private String password;
	
	private Long phone;
	@CreationTimestamp
	private LocalDate createdDate;
	@UpdateTimestamp
	private LocalDate updatedDate;

	
}
