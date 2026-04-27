package com.BillingService.service;

import java.util.List;

import com.BillingService.dto.BillingDto;
import com.BillingService.dto.BillingPageResponse;

public interface BillingService {
	
	BillingDto createBilling(BillingDto billingDto);

    BillingDto getBillingById(Long id);

    BillingPageResponse getAllBillings(int pageNo, int pageSize, String sortBy, String sortDir);

    BillingDto updateBillings(Long id, BillingDto updatedBilling);

    void deleteBilling(Long id);

}
