package com.example.integration_platform.mapper;

import com.example.integration_platform.entity.Vendor;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

@Component
public class VendorCsvParser {
    public List<Vendor> parse(File file) {
        try {
            //transform file to string
            String content = Files.readString(file.toPath());
            String[] lines = content.split("\\R");
            return Arrays.stream(lines)
                    .skip(1)
                    //for every line call toVendor method
                    .map(this::toVendor)
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException("Could not read file: " + file.getName(), e);
        }
    }
    private Vendor toVendor(String line) {
// add -1
        String[] fields = line.split(";");
        if (fields.length != 7) {
            throw new IllegalArgumentException(
                    "Invalid vendor line: expected 7 fields"
            );
        }
        Vendor vendor = new Vendor();
        vendor.setLoginExterne(fields[0]);
        vendor.setNomOrganisation(fields[1]);
        vendor.setPersonneMorale(fields[2]);
        vendor.setCivilite(fields[3]);
        vendor.setNom(fields[4]);
        vendor.setPrenom(fields[5]);
        vendor.setMail(fields[6]);
        return vendor;
    }
}
