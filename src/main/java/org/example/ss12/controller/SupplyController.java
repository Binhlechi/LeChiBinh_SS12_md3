package org.example.ss12.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss12.common.ApiResponse;
import org.example.ss12.dto.request.ImportExportRequest;
import org.example.ss12.dto.request.SupplyCreateRequest;
import org.example.ss12.entity.Supply;
import org.example.ss12.service.SupplyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplies")
@RequiredArgsConstructor
public class SupplyController {

    private final SupplyService supplyService;

    // 1. Tạo vật tư
    @PostMapping
    public ApiResponse<Supply> create(@RequestBody SupplyCreateRequest request) {
        return ApiResponse.success(supplyService.createSupply(request));
    }

    // 2. Cập nhật
    @PutMapping("/{id}")
    public ApiResponse<Supply> update(
            @PathVariable Long id,
            @RequestBody SupplyCreateRequest request) {

        return ApiResponse.success(supplyService.updateSupply(id, request));
    }

    // 3. Xóa mềm
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {

        supplyService.deleteSupply(id);
        return ApiResponse.success("Deleted");
    }

    // 4. Danh sách
    @GetMapping
    public ApiResponse<List<Supply>> getAll() {
        return ApiResponse.success(supplyService.getAll());
    }

    // 5. Search
    @GetMapping("/search")
    public ApiResponse<List<Supply>> search(@RequestParam String name) {

        return ApiResponse.success(supplyService.searchByName(name));
    }

    // 6. Nhập kho
    @PostMapping("/{id}/import")
    public ApiResponse<String> importSupply(
            @PathVariable Long id,
            @RequestBody ImportExportRequest request) {

        supplyService.importSupply(id, request);
        return ApiResponse.success("Import success");
    }

    // 7. Xuất kho
    @PostMapping("/{id}/export")
    public ApiResponse<String> exportSupply(
            @PathVariable Long id,
            @RequestBody ImportExportRequest request) {

        supplyService.exportSupply(id, request);
        return ApiResponse.success("Export success");
    }
}
