package com.example.integration_platform.processor;

import com.example.integration_platform.entity.Vendor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class VendorProcessor {

    public Result process(Vendor vendor) {

        List<String> errors = new ArrayList<>();

        if (vendor.getLoginExterne() == null
                || vendor.getLoginExterne().isBlank()) {
            errors.add("loginExterne is required");
        }

        if (vendor.getNom() == null
                || vendor.getNom().isBlank()) {
            errors.add("nom is required");
        }

        if (vendor.getPrenom() == null
                || vendor.getPrenom().isBlank()) {
            errors.add("prenom is required");
        }

        if (vendor.getMail() == null
                || vendor.getMail().isBlank()) {
            errors.add("mail is required");
        }

        return new Result(vendor, errors);
    }

    public record Result(
            Vendor vendor,
            List<String> errors
    ) {
        public boolean isValid() {
            return errors.isEmpty();
        }
    }
}