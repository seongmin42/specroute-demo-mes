package com.example.mes.production;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "생산실적", description = "공정별 생산실적")
@RestController
@RequestMapping("/api/production-results")
public class ProductionResultController {

    private final ProductionResultService productionResultService;

    public ProductionResultController(ProductionResultService productionResultService) {
        this.productionResultService = productionResultService;
    }

    @Operation(summary = "생산실적 등록")
    @PostMapping
    public ResponseEntity<Object> reportProduction(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        return ResponseEntity.ok(productionResultService.reportProduction(param));
    }

    @Operation(summary = "생산실적 정정", description = "등록된 실적 수정")
    @PutMapping("/{resultId}")
    public ResponseEntity<Object> correctProduction(@PathVariable String resultId, @RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        param.put("resultId", resultId);
        return ResponseEntity.ok(productionResultService.correctProduction(param));
    }

    @Operation(summary = "생산실적 조회")
    @GetMapping
    public ResponseEntity<Object> searchProductionResults(@RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        return ResponseEntity.ok(productionResultService.searchProductionResults(param));
    }
}
