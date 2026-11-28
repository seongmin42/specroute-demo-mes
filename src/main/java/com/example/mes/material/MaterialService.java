package com.example.mes.material;

import java.util.Map;

public interface MaterialService {

    /** 자재 재고 조회 */
    Object getMaterialStock(Map<String, Object> param);

    /** 자재 불출 */
    Object issueMaterial(Map<String, Object> param);

    /** 자재 반납 */
    Object returnMaterial(Map<String, Object> param);
}
