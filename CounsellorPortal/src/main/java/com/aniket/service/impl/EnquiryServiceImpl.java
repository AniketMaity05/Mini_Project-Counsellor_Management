package com.aniket.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.aniket.Dto.ViewEnqsFilterRequest;
import com.aniket.entity.Counsellors;
import com.aniket.entity.Enquiry;
import com.aniket.repo.CounsellorRepo;
import com.aniket.repo.EnquiryRepo;
import com.aniket.service.EnquiryService;

import io.micrometer.common.util.StringUtils;
@Service
public class EnquiryServiceImpl implements EnquiryService {

	private EnquiryRepo enquiryRepo;

	private CounsellorRepo counsellorRepo;

	public EnquiryServiceImpl(EnquiryRepo enquiryRepo, CounsellorRepo counsellorRepo) {
		this.enquiryRepo = enquiryRepo;
		this.counsellorRepo = counsellorRepo;
	}

	@Override
	public boolean addEnquiry(Enquiry enquiry, Integer cousellorId) throws Exception {

		Counsellors counsellor = counsellorRepo.findById(cousellorId).orElse(null);

		if (counsellor == null) {
			throw new Exception("No Counsellor found");
		}

		 enquiry.setCounsellor(counsellor);
		Enquiry save = enquiryRepo.save(enquiry);
		if (save.getEnquiry_Id() != null) {
			return true;
		}
		return false;
	}

	@Override
	public List<Enquiry> getAllEnquiries(Integer CounselloerId) {
		return enquiryRepo.getEnquiriesByCounsellorId(CounselloerId);
		 
	}

	@Override
	public Enquiry getEnquiryById(Integer enqId) {

		return enquiryRepo.findById(enqId).orElse(null);
	}

	@Override
	public List<Enquiry> getEnquiryWithFilter(ViewEnqsFilterRequest filterReq, Integer counsellorId) {
		//QBE implementation(Dynamic Query Preparation)
		
		Enquiry enq=new Enquiry();
		
		if(StringUtils.isNotEmpty(filterReq.getClassMode())) {
			enq.setClassMode(filterReq.getClassMode());
		}
		if(StringUtils.isNotEmpty(filterReq.getCourseName())) {
			enq.setCourseName(filterReq.getCourseName());
		}
		if(StringUtils.isNotEmpty(filterReq.getEnqStatus())) {
			enq.setEnquiryStatus(filterReq.getEnqStatus());
		}
		
		Counsellors c=counsellorRepo.findById(counsellorId).orElse(null);
		enq.setCounsellor(c);
		
		Example<Enquiry> of= Example.of(enq);
		
		List<Enquiry> enqList = enquiryRepo.findAll(of);
		return enqList;
	}
}
