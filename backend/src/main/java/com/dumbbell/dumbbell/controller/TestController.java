package com.dumbbell.dumbbell.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.entity.Test;
import com.dumbbell.dumbbell.service.TestService;
import com.dumbbell.dumbbell.dto.TestDto;
@RestController
@RequestMapping("/tests")
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;

    @PostMapping
    public Test create(@RequestBody TestDto testDto) {
        return testService.save(testDto);
    }
}