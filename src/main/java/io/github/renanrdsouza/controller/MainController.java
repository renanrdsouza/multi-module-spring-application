package io.github.renanrdsouza.controller;

import io.github.renanrdsouza.service.SecondModuleService;
import io.github.renanrdsouza.service.FirstModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired
    private SecondModuleService secondModuleService;

    @Autowired
    private FirstModuleService firstModuleService;

    @GetMapping("/first")
    public String firstModuleName() {
        return firstModuleService.firstModuleName();
    }

    @GetMapping("/second")
    public String secondModuleName() {
        return secondModuleService.secondModuleName();
    }
}
