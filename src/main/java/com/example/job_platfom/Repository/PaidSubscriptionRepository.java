package com.example.job_platfom.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.job_platfom.Entity.PaidSubscription;

@Repository
public interface PaidSubscriptionRepository extends JpaRepository<PaidSubscription,Long> {
	
	List<PaidSubscription>findByrecruiterId(Long recruiterId);
	List<PaidSubscription>findByEmployeeId(Long employeeId);
	List<PaidSubscription>findByUserEmail(String userEmail);

}