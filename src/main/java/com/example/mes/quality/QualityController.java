package com.example.mes.quality;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "품질", description = "품질 검사 및 불량")
@RestController
@RequestMapping("/api/quality")
public class QualityController {

    private final QualityService qualityService;

    public QualityController(QualityService qualityService) {
        this.qualityService = qualityService;
    }

    @Operation(summary = "검사결과 등록")
    @PostMapping("/inspections")
    public ResponseEntity<Object> registerInspection(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        return ResponseEntity.ok(qualityService.registerInspection(param));
    }

    @Operation(summary = "검사이력 조회")
    @GetMapping("/inspections")
    public ResponseEntity<Object> searchInspections(@RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        return ResponseEntity.ok(qualityService.searchInspections(param));
    }

    @Operation(summary = "불량 등록")
    @PostMapping("/defects")
    public ResponseEntity<Object> reportDefect(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        return ResponseEntity.ok(qualityService.reportDefect(param));
    }

    @Operation(summary = "불량 처리", description = "재작업, 폐기, 특채 중 처리 방법을 지정")
    @PostMapping("/defects/{defectId}/disposition")
    public ResponseEntity<Object> dispositionDefect(@PathVariable String defectId, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("defectId", defectId);
        return ResponseEntity.ok(qualityService.dispositionDefect(param));
    }
}
