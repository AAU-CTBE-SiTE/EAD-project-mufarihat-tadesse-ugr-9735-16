package com.heritagelense.heritage.controller;

import com.heritagelense.heritage.dto.HeritageRequest;
import com.heritagelense.heritage.entity.Heritage;
import com.heritagelense.heritage.service.HeritageService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/heritage")
public class HeritageController {

    private final HeritageService heritageService;

    public HeritageController(HeritageService heritageService) {
        this.heritageService = heritageService;
    }

    // Create heritage record
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Heritage createHeritage(
            @Valid @RequestBody HeritageRequest request) {

        return heritageService.createHeritage(request);
    }

    // Get all approved heritage records
    @GetMapping
    public List<Heritage> getApprovedHeritage() {

        return heritageService.getApprovedHeritage();
    }

    // Get heritage by ID
    @GetMapping("/{id}")
    public Heritage getHeritageById(@PathVariable Long id) {

        return heritageService.getHeritageById(id);
    }

    // Update heritage
    @PutMapping("/{id}")
    public Heritage updateHeritage(
            @PathVariable Long id,
            @Valid @RequestBody HeritageRequest request) {

        return heritageService.updateHeritage(id, request);
    }

    // Delete heritage
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHeritage(@PathVariable Long id) {

        heritageService.deleteHeritage(id);
    }

    // Submit heritage for review
    @PatchMapping("/{id}/submit")
    public Heritage submitHeritage(@PathVariable Long id) {

        return heritageService.submitHeritage(id);
    }

    // Admin: Get submitted heritage records
    @GetMapping("/admin/pending")
    public List<Heritage> getSubmittedHeritage() {
        return heritageService.getSubmittedHeritage();
    }

    // Admin: Approve heritage
    @PatchMapping("/{id}/approve")
    public Heritage approveHeritage(@PathVariable Long id) {
        return heritageService.approveHeritage(id);
    }

    // Admin: Reject heritage
    @PatchMapping("/{id}/reject")
    public Heritage rejectHeritage(@PathVariable Long id) {
        return heritageService.rejectHeritage(id);
    }
}