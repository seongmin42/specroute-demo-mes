package com.example.mes.equipment;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "설비", description = "설비 상태 및 보전")
@RestController
@RequestMapping("/api/equipments")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @Operation(summary = "설비 상태 조회")
    @GetMapping("/{eqpId}/status")
    public ResponseEntity<Object> getEquipmentStatus(@Parameter(description = "설비 ID") @PathVariable String eqpId, @RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        param.put("eqpId", eqpId);
        return ResponseEntity.ok(equipmentService.getEquipmentStatus(param));
    }

    @Operation(summary = "설비 고장 신고")
    @PostMapping("/{eqpId}/breakdowns")
    public ResponseEntity<Object> reportBreakdown(@Parameter(description = "설비 ID") @PathVariable String eqpId, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("eqpId", eqpId);
        return ResponseEntity.ok(equipmentService.reportBreakdown(param));
    }

    @Operation(summary = "정비 요청")
    @PostMapping("/{eqpId}/maintenance-requests")
    public ResponseEntity<Object> requestMaintenance(@Parameter(description = "설비 ID") @PathVariable String eqpId, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("eqpId", eqpId);
        return ResponseEntity.ok(equipmentService.requestMaintenance(param));
    }

    @Operation(summary = "정비 이력 조회")
    @GetMapping("/{eqpId}/maintenance-history")
    public ResponseEntity<Object> searchMaintenanceHistory(@Parameter(description = "설비 ID") @PathVariable String eqpId, @RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        param.put("eqpId", eqpId);
        return ResponseEntity.ok(equipmentService.searchMaintenanceHistory(param));
    }
}
