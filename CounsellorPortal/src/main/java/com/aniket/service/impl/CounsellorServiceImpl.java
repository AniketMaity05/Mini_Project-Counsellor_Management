package com.aniket.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.aniket.Dto.DashboardResponse;
import com.aniket.entity.Counsellors;
import com.aniket.entity.Enquiry;
import com.aniket.repo.CounsellorRepo;
import com.aniket.repo.EnquiryRepo;
import com.aniket.service.CounsellorService;
@Service
public class CounsellorServiceImpl implements CounsellorService{

	private CounsellorRepo counsellorRepo;
	
	private EnquiryRepo enquiryRepo;
	
	public CounsellorServiceImpl(CounsellorRepo counsellorRepo, EnquiryRepo enquiryRepo) {
		this.counsellorRepo = counsellorRepo;
		this.enquiryRepo = enquiryRepo;
	}

	@Override
	public DashboardResponse getDashboardInfo(Integer counsellorId) {
		DashboardResponse dashRes=new DashboardResponse();
		List<Enquiry> enquiryList = enquiryRepo.getEnquiriesByCounsellorId(counsellorId);
		
		int totalEnquiry=enquiryList.size();
		
		int enrolledEnq = enquiryList.stream()
							  .filter(n->n.getEnquiryStatus().equalsIgnoreCase("enrolled"))
							  .collect(Collectors.toList())
							  .size();
		
		int openEnq = enquiryList.stream()
				   .filter(n->n.getEnquiryStatus().equalsIgnoreCase("open"))
				   .collect(Collectors.toList())
				   .size();
		
		int lossEnq=enquiryList.stream()
				   .filter(n->n.getEnquiryStatus().equalsIgnoreCase("lost"))
				   .collect(Collectors.toList())
				   .size();
		
		dashRes.setEnrolledEnquiry(enrolledEnq);
		dashRes.setLossEnquiry(lossEnq);
		dashRes.setOpenEnquiry(openEnq);
		dashRes.setTotalEnquiry(totalEnquiry);
		return dashRes;
	}
	
	@Override
	public Counsellors login(String email, String password) {
		
		Counsellors counsellor = counsellorRepo.findByEmailAndPassword(email, password);
		//return counsellorRepo.findByEmailAndPassword(email, password);
		return counsellor;
	}
	
	@Override
	public boolean register(Counsellors counsellor) {
	
		Counsellors save=counsellorRepo.save(counsellor);
		if(save.getCounsellor_Id() !=null) {
			return true;
		}
			return true;
	}
	
	@Override
	public Counsellors findByEmail(String email) {
		return counsellorRepo.findByEmail(email);
	}
}
