package com.in28minutes.limitsservice.controller;

import com.in28minutes.limitsservice.bean.Limits;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/limits")
public class LimitsController {

    @GetMapping()
    public Limits retrieveLimits() {
        return new Limits(1, 1000);
    }
}
