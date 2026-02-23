package com.agh.osmbe.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/supplies-records")
public class SupplyRecordController {

    @Operation(summary = "비품 관리 내역")
    @GetMapping
    public void getSupplyRecords() {

    }

}
