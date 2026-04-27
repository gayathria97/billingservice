package com.BillingService.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.BillingService.dto.BillingDto;
import com.BillingService.dto.BillingPageResponse;
import com.BillingService.entity.Billing;
import com.BillingService.exception.ResourceNotFoundException;
import com.BillingService.mapper.BillingMapper;
import com.BillingService.repository.BillingRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BillingServiceImpl implements BillingService {

    @Autowired
    private BillingRepository billingRepository;

    @Override
    public BillingDto createBilling(BillingDto billingDto) {
        Billing billing = BillingMapper.mapToBilling(billingDto);
        Billing savedBilling = billingRepository.save(billing);
        return BillingMapper.mapToBillingDto(savedBilling);
    }

    @Override
    public BillingDto getBillingById(Long id) {
        Billing billing = billingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No billing status available at this time: " + id));
        return BillingMapper.mapToBillingDto(billing);
    }

    @Override
    public BillingPageResponse getAllBillings(int pageNo, int pageSize, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Billing> billingPage = billingRepository.findAll(pageable);

        List<BillingDto> content = billingPage.getContent()
                .stream()
                .map(BillingMapper::mapToBillingDto)
                .collect(Collectors.toList());

        return new BillingPageResponse(
                content,
                billingPage.getNumber(),
                billingPage.getSize(),
                billingPage.getTotalElements(),
                billingPage.getTotalPages(),
                billingPage.isLast()
        );
    }

    @Override
    public BillingDto updateBillings(Long id, BillingDto updatedBilling) {

        Billing billing = billingRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No billing status available at this time: " + id)
        );

        billing.setAppointmentId(updatedBilling.getAppointmentId());
        billing.setAmount(updatedBilling.getAmount());
        billing.setPaymentStatus(updatedBilling.getPaymentStatus());
        billing.setBillingDate(updatedBilling.getBillingDate());
        billing.setPaymentDate(updatedBilling.getPaymentDate());

        Billing updatedBillingObj = billingRepository.save(billing);

        return BillingMapper.mapToBillingDto(updatedBillingObj);
    }

    @Override
    public void deleteBilling(Long id) {
        Billing billing = billingRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Billing status not available at this time: " + id)
        );
        billingRepository.deleteById(id);
    }
}