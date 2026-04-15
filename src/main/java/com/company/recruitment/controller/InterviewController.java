package com.company.recruitment.controller;

import com.company.recruitment.dto.ApiResponse;
import com.company.recruitment.dto.InterviewDto;
import com.company.recruitment.dto.InterviewFeedbackRequest;
import com.company.recruitment.dto.InterviewRequest;
import com.company.recruitment.dto.PageResponse;
import com.company.recruitment.service.InterviewService;
import com.company.recruitment.util.SecurityUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/interviews")
@RequiredArgsConstructor
@Slf4j
public class InterviewController {

    private final InterviewService interviewService;

    @PostMapping
    @PreAuthorize("hasAnyRole('RECRUITER','ADMIN')")
    public ResponseEntity<ApiResponse<InterviewDto>> scheduleInterview(
            @Valid @RequestBody InterviewRequest request) {
        log.info("Scheduling interview for application: {}", request.getApplicationId());
        InterviewDto response = interviewService.scheduleInterview(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Interview scheduled successfully"));
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<InterviewDto>> getInterviewById(@PathVariable UUID id) {
        log.info("Fetching interview by id: {}", id);
        InterviewDto response = interviewService.getInterviewById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Interview fetched successfully"));
    }

    @GetMapping("/application/{appId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<List<InterviewDto>>> getInterviewsByApplication(
            @PathVariable UUID appId) {
        log.info("Fetching interviews for application: {}", appId);
        List<InterviewDto> response = interviewService.getInterviewsByApplication(appId);
        return ResponseEntity.ok(ApiResponse.success(response, "Interviews fetched successfully"));
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('RECRUITER','ADMIN','CANDIDATE')")
    public ResponseEntity<ApiResponse<PageResponse<InterviewDto>>> getMyInterviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        UUID userId = SecurityUtil.getCurrentUserId();
        PageResponse<InterviewDto> response;

        if (SecurityUtil.hasRole("ROLE_ADMIN")) {
            log.info("Fetching interviews for admin: {}", userId);
            response = interviewService.getAllInterviews(page, size);
        } else if (SecurityUtil.hasRole("ROLE_CANDIDATE")) {
            log.info("Fetching interviews for candidate: {}", userId);
            response = interviewService.getCandidateInterviews(userId, page, size);
        } else {
            log.info("Fetching interviews for recruiter: {}", userId);
            response = interviewService.getRecruiterInterviews(userId, page, size);
        }
        return ResponseEntity.ok(ApiResponse.success(response, "Interviews fetched successfully"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('RECRUITER','ADMIN')")
    public ResponseEntity<ApiResponse<InterviewDto>> updateInterview(
            @PathVariable UUID id,
            @Valid @RequestBody InterviewRequest request) {
        log.info("Updating interview: {}", id);
        InterviewDto response = interviewService.updateInterview(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Interview updated successfully"));
    }

    @PutMapping("/{id}/feedback")
    @PreAuthorize("hasAnyRole('RECRUITER','ADMIN')")
    public ResponseEntity<ApiResponse<InterviewDto>> addFeedback(
            @PathVariable UUID id,
            @Valid @RequestBody InterviewFeedbackRequest request) {
        log.info("Adding feedback for interview: {}", id);
        InterviewDto response = interviewService.addFeedback(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Feedback added successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('RECRUITER','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> cancelInterview(@PathVariable UUID id) {
        log.info("Cancelling interview: {}", id);
        interviewService.cancelInterview(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Interview cancelled successfully"));
    }

    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasAnyRole('RECRUITER','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> cancelInterviewViaPut(@PathVariable UUID id) {
        log.info("Cancelling interview via PUT: {}", id);
        interviewService.cancelInterview(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Interview cancelled successfully"));
    }
}
