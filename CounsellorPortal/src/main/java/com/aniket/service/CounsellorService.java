package com.aniket.service;

import com.aniket.Dto.DashboardResponse;
import com.aniket.entity.Counsellors;

public interface CounsellorService {
	public Counsellors login(String email, String password);
	
	public boolean register(Counsellors counsellor);
	
	public Counsellors findByEmail(String email);
	
	public DashboardResponse getDashboardInfo(Integer counsellorId);
}

