package com.example.mes.workorder;

import java.util.Map;

public interface WorkOrderService {

    /** 작업지시 등록 */
    Object createWorkOrder(Map<String, Object> param);

    /** 작업지시 상세 조회 */
    Object getWorkOrder(Map<String, Object> param);

    /** 작업지시 목록 조회 */
    Object searchWorkOrders(Map<String, Object> param);

    /** 작업지시 수정 */
    Object updateWorkOrder(Map<String, Object> param);

    /** 작업지시 취소 */
    Object cancelWorkOrder(Map<String, Object> param);

    /** 작업지시 보류 */
    Object holdWorkOrder(Map<String, Object> param);

    /** 작업지시 보류 해제 */
    Object releaseWorkOrder(Map<String, Object> param);
}
