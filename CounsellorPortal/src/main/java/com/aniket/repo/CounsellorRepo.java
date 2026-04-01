package com.aniket.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aniket.entity.Counsellors;

public interface CounsellorRepo extends JpaRepository<Counsellors, Integer> {
	
	//select * from counsellor_tbl where email=: email and password=: password
	public Counsellors findByEmailAndPassword(String email, String password);
	
	//select * from counsellor_tbl where email = :email
	public Counsellors findByEmail(String email);
}
