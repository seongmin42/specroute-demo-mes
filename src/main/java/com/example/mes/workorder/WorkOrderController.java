package com.example.mes.workorder;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "작업지시", description = "생산 작업지시 관리")
@RestController
@RequestMapping("/api/work-orders")
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    public WorkOrderController(WorkOrderService workOrderService) {
        this.workOrderService = workOrderService;
    }

    @Operation(summary = "작업지시 등록")
    @PostMapping
    public ResponseEntity<Object> createWorkOrder(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        return ResponseEntity.ok(workOrderService.createWorkOrder(param));
    }

    @Operation(summary = "작업지시 상세 조회", description = "작업지시 번호로 상세 정보를 조회한다.")
    @GetMapping("/{woNo}")
    public ResponseEntity<Object> getWorkOrder(@Parameter(description = "작업지시 번호") @PathVariable String woNo, @RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        param.put("woNo", woNo);
        return ResponseEntity.ok(workOrderService.getWorkOrder(param));
    }

    @Operation(summary = "작업지시 목록 조회")
    @GetMapping
    public ResponseEntity<Object> searchWorkOrders(@RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        return ResponseEntity.ok(workOrderService.searchWorkOrders(param));
    }

    @Operation(summary = "작업지시 수정")
    @PutMapping("/{woNo}")
    public ResponseEntity<Object> updateWorkOrder(@Parameter(description = "작업지시 번호") @PathVariable String woNo, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("woNo", woNo);
        return ResponseEntity.ok(workOrderService.updateWorkOrder(param));
    }

    @Operation(summary = "작업지시 취소", description = "작업지시를 취소한다.")
    @PostMapping("/{woNo}/cancel")
    public ResponseEntity<Object> cancelWorkOrder(@Parameter(description = "작업지시 번호") @PathVariable String woNo, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("woNo", woNo);
        return ResponseEntity.ok(workOrderService.cancelWorkOrder(param));
    }

    @Operation(summary = "작업지시 보류")
    @PostMapping("/{woNo}/hold")
    public ResponseEntity<Object> holdWorkOrder(@Parameter(description = "작업지시 번호") @PathVariable String woNo, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("woNo", woNo);
        return ResponseEntity.ok(workOrderService.holdWorkOrder(param));
    }

    @Operation(summary = "작업지시 보류 해제")
    @PostMapping("/{woNo}/release")
    public ResponseEntity<Object> releaseWorkOrder(@Parameter(description = "작업지시 번호") @PathVariable String woNo, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("woNo", woNo);
        return ResponseEntity.ok(workOrderService.releaseWorkOrder(param));
    }
}
