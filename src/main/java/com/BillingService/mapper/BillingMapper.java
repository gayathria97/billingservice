package com.BillingService.mapper;

import com.BillingService.dto.BillingDto;
import com.BillingService.entity.Billing;

public class BillingMapper {
	
	public static BillingDto mapToBillingDto(Billing billing) {
		return new BillingDto(
				billing.getId(),
				billing.getAppointmentId(),
				billing.getAmount(),
				billing.getPaymentStatus(),
				billing.getBillingDate(),
				billing.getPaymentDate()
				);
	}
	
	public static Billing mapToBilling(BillingDto billingDto) {
		return new Billing(
				billingDto.getId(),
				billingDto.getAppointmentId(),
				billingDto.getAmount(),
				billingDto.getPaymentStatus(),
				billingDto.getBillingDate(),
				billingDto.getPaymentDate()
				);
	}

}
