package com.agh.osmbe.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/supplies")
public class SupplyController {

    @Operation(summary = "비품 목록 전체 조회")
    @GetMapping
    public void getSupplies() {
    }

    @Operation(summary = "비품 목록 단일 조회")
    @GetMapping("/{id}")
    public void getSupply(@PathVariable Long id) {
    }


    @Operation(summary = "비품 목록 단일 생성", tags = "관리자")
    @PostMapping
    public void createSupply() { // 생성의 의미로 register X
    }

    @Operation(summary = "비품 수정", tags = "관리자")
    @PutMapping("/{id}")
    public void updateSupply(@PathVariable Long id) {
    }

    @Operation(summary = "비품 삭제(SOFT DELETE)", tags = "관리자")
    @DeleteMapping("/{id}")
    public void deleteSupply(@PathVariable Long id) {
    }
}
