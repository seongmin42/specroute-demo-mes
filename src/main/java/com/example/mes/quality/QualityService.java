package com.example.mes.quality;

import java.util.Map;

public interface QualityService {

    /** 검사결과 등록 */
    Object registerInspection(Map<String, Object> param);

    /** 검사이력 조회 */
    Object searchInspections(Map<String, Object> param);

    /** 불량 등록 */
    Object reportDefect(Map<String, Object> param);

    /** 불량 처리 */
    Object dispositionDefect(Map<String, Object> param);
}
