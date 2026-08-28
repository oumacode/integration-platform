package com.example.integration_platform.service;

import com.example.integration_platform.entity.Vendor;
import com.example.integration_platform.repository.VendorRepository;
import org.springframework.stereotype.Service;

@Service
public class VendorService {

    private final VendorRepository vendorRepository;
    public VendorService(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    public void process(Vendor vendor) {
        vendorRepository.save(vendor);
    }
}
