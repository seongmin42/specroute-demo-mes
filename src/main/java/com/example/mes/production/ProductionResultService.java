package com.example.mes.production;

import java.util.Map;

public interface ProductionResultService {

    /** 생산실적 등록 */
    Object reportProduction(Map<String, Object> param);

    /** 생산실적 정정 */
    Object correctProduction(Map<String, Object> param);

    /** 생산실적 조회 */
    Object searchProductionResults(Map<String, Object> param);
}
