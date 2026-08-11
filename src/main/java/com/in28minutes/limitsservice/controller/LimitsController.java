package com.in28minutes.limitsservice.controller;

import com.in28minutes.limitsservice.bean.Limits;
import com.in28minutes.limitsservice.config.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/limits")
public class LimitsController {

    private final Configuration configuration;

    LimitsController(Configuration configuration) {
        this.configuration = configuration;
    }

    @GetMapping()
    public Limits retrieveLimits() {
        return new Limits(configuration.getMinimum(), configuration.getMaximum());
    }
}
