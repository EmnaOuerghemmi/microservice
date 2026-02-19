package com.inatec.billingservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "formateur-service")
public interface FormateurServiceClient {

    @GetMapping("/api/formateurs/{id}")
    Map<String, Object> getFormateurById(@PathVariable("id") Long id);
}
