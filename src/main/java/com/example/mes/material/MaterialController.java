package com.example.mes.material;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "자재", description = "자재 재고 및 불출")
@RestController
@RequestMapping("/api/materials")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @Operation(summary = "자재 재고 조회")
    @GetMapping("/stocks")
    public ResponseEntity<Object> getMaterialStock(@RequestParam Map<String, String> query) {
        Map<String, Object> param = new HashMap<>(query);
        return ResponseEntity.ok(materialService.getMaterialStock(param));
    }

    @Operation(summary = "자재 불출", description = "생산 라인으로 자재를 불출")
    @PostMapping("/issues")
    public ResponseEntity<Object> issueMaterial(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        return ResponseEntity.ok(materialService.issueMaterial(param));
    }

    @Operation(summary = "자재 반납")
    @PostMapping("/returns")
    public ResponseEntity<Object> returnMaterial(@RequestBody(required = false) Map<String, Object> body) {
        Map<String, Object> param = body == null ? new HashMap<>() : new HashMap<>(body);
        return ResponseEntity.ok(materialService.returnMaterial(param));
    }
}
