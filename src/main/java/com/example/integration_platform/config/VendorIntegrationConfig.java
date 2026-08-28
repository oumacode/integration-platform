package com.example.integration_platform.config;

import com.example.integration_platform.entity.Vendor;
import com.example.integration_platform.mapper.VendorCsvParser;
import com.example.integration_platform.processor.VendorProcessor;
import com.example.integration_platform.service.VendorService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.dsl.IntegrationFlow;
import java.io.File;
import static org.springframework.integration.file.dsl.Files.inboundAdapter;

@Configuration
public class VendorIntegrationConfig {

    private final VendorCsvParser vendorCsvParser;
    private final VendorProcessor vendorProcessor;
    private final VendorService vendorService;
    public VendorIntegrationConfig(VendorCsvParser vendorCsvParser, VendorProcessor vendorProcessor,VendorService vendorService) {
        this.vendorCsvParser = vendorCsvParser;
        this.vendorProcessor = vendorProcessor;
        this.vendorService = vendorService;
    }
    @Bean
    public IntegrationFlow vendorFlow() {
        return IntegrationFlow
                .from(inboundAdapter(new File("src/main/resources/input")))
                //returns a list of vendors
                .transform(File.class, vendorCsvParser::parse)
                .split()
                //returns Result(vendor, errors)
                .transform(Vendor.class, vendorProcessor::process)
                .route(VendorProcessor.Result.class, result -> result.isValid() ? "valid":"invalid")
                .get();
    }
    @Bean
    public IntegrationFlow validVendorFlow() {
        return  IntegrationFlow
                .from("valid")
                .transform(VendorProcessor.Result.class, VendorProcessor.Result::vendor)
                .handle(vendorService,"process")
                .get();
    }
    @Bean
    public IntegrationFlow invalidVendorFlow() {
        return  IntegrationFlow
                .from("invalid")
                .handle(message -> {
                    VendorProcessor.Result result = (VendorProcessor.Result) message.getPayload();
                    System.out.println("Invalid vendor: " + result.vendor().getLoginExterne());
                    System.out.println("Errors: " + result.errors());
                })
                .get();
    }
}