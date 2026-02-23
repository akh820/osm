package com.agh.osmbe.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/supplies-requests")
public class SupplyRequestController {

    @Operation(summary = "결재 요청")
    @PostMapping
    public void submitRequest() {
    }

    @Operation(summary = "결재 승인")
    @PutMapping("/{id}/approve")
    public void approveRequest(@PathVariable Long id) {
    }

    @Operation(summary = "결재 거절")
    @PutMapping("/{id}/reject")
    public void rejectRequest(@PathVariable Long id) {
    }

//    @PutMapping("/{id}/return")
//    public void confirmRequest() {
//    }

}
