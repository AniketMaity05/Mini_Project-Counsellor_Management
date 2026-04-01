package com.aniket.Dto;

import lombok.Data;

@Data
public class DashboardResponse {

	private Integer totalEnquiry;
	private Integer OpenEnquiry;
	private Integer enrolledEnquiry;
	private Integer lossEnquiry;
	
	
}
