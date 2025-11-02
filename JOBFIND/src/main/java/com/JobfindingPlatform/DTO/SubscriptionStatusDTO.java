package com.JobfindingPlatform.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionStatusDTO {
	private int totalPayments;
	private int paidUsers;
	private double totalRevenue;
	private double averageRevenuePerUser;
	private int activePlans;
	
	
	

}
