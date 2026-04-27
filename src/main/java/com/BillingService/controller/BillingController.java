package com.BillingService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.BillingService.dto.BillingDto;
import com.BillingService.dto.BillingPageResponse;
import com.BillingService.service.BillingService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/billings")
@CrossOrigin("*")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @PostMapping
    public ResponseEntity<BillingDto> createBilling(@RequestBody BillingDto billingDto) {
        BillingDto savedBilling = billingService.createBilling(billingDto);
        return new ResponseEntity<>(savedBilling, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<BillingDto> getAppointmentById(@PathVariable("id") Long id) {
        BillingDto billingDto = billingService.getBillingById(id);
        return ResponseEntity.ok(billingDto);
    }

    @GetMapping
    public ResponseEntity<BillingPageResponse> getAllBillings(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "5", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        BillingPageResponse billings = billingService.getAllBillings(pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok(billings);
    }

    @PutMapping("{id}")
    public ResponseEntity<BillingDto> updatedBilling(
            @PathVariable("id") Long id,
            @RequestBody BillingDto updatedBilling) {
        BillingDto billingDto = billingService.updateBillings(id, updatedBilling);
        return ResponseEntity.ok(billingDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteBilling(@PathVariable("id") Long id) {
        billingService.deleteBilling(id);
        return ResponseEntity.ok("Billing deleted successfully");
    }
}