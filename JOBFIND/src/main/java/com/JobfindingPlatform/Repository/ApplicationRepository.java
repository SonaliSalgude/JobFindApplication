package com.JobfindingPlatform.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.JobfindingPlatform.Entity.Application;
import com.JobfindingPlatform.Enum.JobType;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Long> {
	List<Application>findByJobSeekerEmail(String jobSeekerEmail);
	List<Application>findByJobRecruiterEmail(String jobRecruiterEmail);
	
	Optional<Application>findByJobSeekerEmailAndJobId(String jobSeekerEmail,Long jobId);
	Optional<Application>findByJobTitle(String jobTitle);
	Optional<Application>findByJobType(JobType jobType);

}
