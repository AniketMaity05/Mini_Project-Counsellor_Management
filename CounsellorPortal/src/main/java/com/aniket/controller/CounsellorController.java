package com.aniket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.aniket.Dto.DashboardResponse;
import com.aniket.entity.Counsellors;
import com.aniket.service.CounsellorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {

	private CounsellorService counsellorService;

	public CounsellorController(CounsellorService counsellorService) {
		this.counsellorService = counsellorService;
	}

	@GetMapping("/")
	public String index(Model model) {
		Counsellors cobj = new Counsellors();
		model.addAttribute("counsellor", cobj);
		return "index";
	}

	@PostMapping("/login")
	public String handleLoginBtn(@ModelAttribute("counsellor") Counsellors counsellor, HttpServletRequest request, Model model) {
		Counsellors c = counsellorService.login(counsellor.getEmail(), counsellor.getPassword());
		if (c == null) {
			model.addAttribute("emsg", "Invalid Credentials");
			return "index";
		} else {

			HttpSession session = request.getSession(true);
			session.setAttribute("counsellor_Id", c.getCounsellor_Id());

			return "redirect:/dashboard";
		}
	}

	
	@GetMapping("/register")
	public String registerPage(Model model) {
		Counsellors obj = new Counsellors();
		model.addAttribute("counsellor", obj);
		return "register";
	}

	
	@PostMapping("/register")
	public String handleRegistration(@ModelAttribute("counsellor") Counsellors counsellor, Model model) {

		Counsellors byEmail = counsellorService.findByEmail(counsellor.getEmail());
		if (byEmail != null) {
			model.addAttribute("emsg", "Duplicate Email");
			return "register";
		}

		boolean isRegister = counsellorService.register(counsellor);
		if (isRegister) {
			model.addAttribute("smsg", "Registration Success");
		} else {
			model.addAttribute("emsg", "Registration Failed");
		}
		return "register";
	}

	
	@GetMapping("/logout")
	public String logout(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		session.invalidate();
		return "redirect:/";
	}
	
	@GetMapping("/dashboard")
	public String displayDashboard(HttpServletRequest req, Model model) {
		HttpSession session=req.getSession(false);
		Integer counsellorId=(Integer)session.getAttribute("counsellor_Id");
		
		DashboardResponse dbobj = counsellorService.getDashboardInfo(counsellorId);
		model.addAttribute("dashboardInfo", dbobj);
		
		
		return "dashboard";
	}
}
