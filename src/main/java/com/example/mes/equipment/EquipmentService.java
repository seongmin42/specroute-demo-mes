package com.example.mes.equipment;

import java.util.Map;

public interface EquipmentService {

    /** 설비 상태 조회 */
    Object getEquipmentStatus(Map<String, Object> param);

    /** 설비 고장 신고 */
    Object reportBreakdown(Map<String, Object> param);

    /** 정비 요청 */
    Object requestMaintenance(Map<String, Object> param);

    /** 정비 이력 조회 */
    Object searchMaintenanceHistory(Map<String, Object> param);
}
