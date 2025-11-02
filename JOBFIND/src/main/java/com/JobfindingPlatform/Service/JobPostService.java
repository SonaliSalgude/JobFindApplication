package com.JobfindingPlatform.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.JobfindingPlatform.DTO.JobPostDTO;
import com.JobfindingPlatform.Entity.JobPost;
import com.JobfindingPlatform.Repository.JobPostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobPostService {
	@Autowired
	private JobPostRepository jobPostRepo;
	
	public String createJobPost(JobPostDTO dto) {
		JobPost job = new JobPost();
		
		job.setCompanyName(dto.getCompanyName());
		job.setJobType(dto.getJobType());
		job.setJobCategory(dto.getJobCategory());
		job.setJobDescription(dto.getJobDescription());
		job.setJobLocation(dto.getJobLocation());
		job.setJobTitle(dto.getJobTitle());
		job.setPostedBy(dto.getPostedBy());
		job.setRemote(dto.getRemote());
		job.setPostedAt(dto.getPostedAt());
		
		jobPostRepo.save(job);
		
		return "Job got Posted";
	}
	
	public List<JobPostDTO>getAllJobs(){
		return jobPostRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<JobPostDTO>getJobByCompanyName(String companyName){
		return jobPostRepo.findByCompanyName(companyName).stream().map(this::mapToDTO).collect(Collectors.toList());
	} 
	private JobPostDTO mapToDTO(JobPost jobPost) {
		JobPostDTO dto = new JobPostDTO();
		
		dto.setCompanyName(jobPost.getCompanyName());
		dto.setJobCategory(jobPost.getJobCategory());
		dto.setJobDescription(jobPost.getJobDescription());
		dto.setJobType(jobPost.getJobType());
		dto.setJobTitle(jobPost.getJobTitle());
		dto.setPostedBy(jobPost.getPostedBy());
		dto.setJobLocation(jobPost.getJobLocation());
		dto.setPostedAt(jobPost.getPostedAt());
		dto.setRemote(jobPost.getRemote());
		
		return dto;
	}

}
