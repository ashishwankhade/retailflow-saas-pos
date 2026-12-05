package com.retailflow.service;



import com.retailflow.payload.AdminAnalysis.DashboardSummaryDTO;
import com.retailflow.payload.AdminAnalysis.StoreRegistrationStatDTO;
import com.retailflow.payload.AdminAnalysis.StoreStatusDistributionDTO;


import java.util.List;

public interface AdminDashboardService {

    DashboardSummaryDTO getDashboardSummary();

    List<StoreRegistrationStatDTO> getLast7DayRegistrationStats();

    StoreStatusDistributionDTO getStoreStatusDistribution();
}
