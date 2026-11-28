package com.tiwaritech.microservices.limits_service.controller;

import com.tiwaritech.microservices.limits_service.bean.Configuration;
import com.tiwaritech.microservices.limits_service.bean.Limits;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LimitsController {

    @Autowired
    private Configuration configuration;

    @GetMapping("/limits")
    public Limits getLimits(){
        return new Limits(configuration.getMinimum(), configuration.getMaximum());
    }

}
