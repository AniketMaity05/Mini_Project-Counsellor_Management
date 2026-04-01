package com.aniket.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.aniket.entity.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer>{
	@Query(value="select * from Enquiry_tbl where counsellor_Id=:counsellorId", nativeQuery=true)
	public List<Enquiry> getEnquiriesByCounsellorId(Integer counsellorId); 

}
