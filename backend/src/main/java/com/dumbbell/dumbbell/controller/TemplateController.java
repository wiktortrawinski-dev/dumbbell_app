package com.dumbbell.dumbbell.controller;
import com.dumbbell.dumbbell.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.service.TemplateService;
import java.util.List;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
public class TemplateController {

    private final TemplateService templateService;

    @PostMapping
    public ResponseEntity<?> createTemplate(@RequestBody WorkoutTemplateRequest dto) {
        templateService.saveTemplate(dto);
        return ResponseEntity.ok(java.util.Collections.singletonMap("message", "Template saved successfully"));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutTemplateResponse>> getAllTemplates() {
        List<WorkoutTemplateResponse> templates = templateService.getAllTemplatesForUser();
        return ResponseEntity.ok(templates);
    }
}