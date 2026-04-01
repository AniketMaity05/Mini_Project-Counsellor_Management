package com.aniket.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.aniket.Dto.DashboardResponse;
import com.aniket.Dto.ViewEnqsFilterRequest;
import com.aniket.entity.Enquiry;
import com.aniket.service.EnquiryService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {
	
	private EnquiryService enqService;
	
	public EnquiryController(EnquiryService enqService){
		this.enqService=enqService;
	}
	
	@GetMapping("/enquiry")
	public String addEnquiryPage(Model model) {
		Enquiry enquiry=new Enquiry();
		model.addAttribute("enquiry", enquiry);
		return "enquiryForm";
	}
	
	
	@PostMapping("/addEnquiry")
	public String handleAddEnquiry( Enquiry enquiry, HttpServletRequest req, Model model)throws Exception {
		
		HttpSession session=req.getSession(false);
		Integer counsellorId=(Integer)session.getAttribute("counsellor_Id");
		boolean isSaved=enqService.addEnquiry(enquiry, counsellorId);
		
		if(isSaved) {
			model.addAttribute("smsg", "Enquiry Added");
		}else {
			model.addAttribute("emsg","Failed to add Enquiry");
		}
		
		
		return "enquiryForm";
	}
	
	@GetMapping("/view-enquiries")
	public String getEnquires(HttpServletRequest request, Model model) {

		HttpSession session=request.getSession(false);
		Integer counsellorId = (Integer)session.getAttribute("counsellor_Id");
		List<Enquiry> enqList=enqService.getAllEnquiries(counsellorId);
		model.addAttribute("enquiries", enqList);
		
		ViewEnqsFilterRequest filterReq=new ViewEnqsFilterRequest();
		model.addAttribute("viewEnqsFilterRequest",filterReq);
		
		
		return "viewEnqsPage";
	}
	@PostMapping("/filter-enqs")
	public String filterEnquries(ViewEnqsFilterRequest viewEnqsFilterRequest, HttpServletRequest req ,Model model) {
		HttpSession session=req.getSession(false);
		Integer counsellorId = (Integer)session.getAttribute("counsellor_Id");

		List<Enquiry> enqsList=enqService.getEnquiryWithFilter(viewEnqsFilterRequest, counsellorId);
		model.addAttribute("enquiries",enqsList);
		return "viewEnqsPage";
	}
	
}
