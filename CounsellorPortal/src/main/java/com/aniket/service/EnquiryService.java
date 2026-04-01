package com.aniket.service;

import java.util.List;


import com.aniket.Dto.ViewEnqsFilterRequest;
import com.aniket.entity.Enquiry;
public interface EnquiryService {
	
	public boolean addEnquiry(Enquiry enquiry, Integer cousellorId) throws Exception;
	
	public List<Enquiry> getAllEnquiries(Integer CounselloerId);
	
	public List<Enquiry> getEnquiryWithFilter(ViewEnqsFilterRequest filterReg, Integer counsellorId);
	
	public Enquiry getEnquiryById(Integer enqId);
	
}
