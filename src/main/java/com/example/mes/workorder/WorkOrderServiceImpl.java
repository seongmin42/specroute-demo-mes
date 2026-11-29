package com.example.mes.workorder;

import com.example.mes.common.IdGenerator;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkOrderServiceImpl implements WorkOrderService {

    private final WorkOrderMapper workOrderMapper;
    private final IdGenerator idGenerator;

    public WorkOrderServiceImpl(WorkOrderMapper workOrderMapper, IdGenerator idGenerator) {
        this.workOrderMapper = workOrderMapper;
        this.idGenerator = idGenerator;
    }

    @Override
    @Transactional
    public Object createWorkOrder(Map<String, Object> param) {
        param.put("woNo", idGenerator.next("WO"));
        param.putIfAbsent("woType", "NORMAL");
        workOrderMapper.insertWorkOrder(param);
        return workOrderMapper.selectWorkOrder(param);
    }

    @Override
    @Transactional(readOnly = true)
    public Object getWorkOrder(Map<String, Object> param) {
        return workOrderMapper.selectWorkOrder(param);
    }

    @Override
    @Transactional(readOnly = true)
    public Object searchWorkOrders(Map<String, Object> param) {
        return workOrderMapper.selectWorkOrderList(param);
    }

    @Override
    @Transactional
    public Object updateWorkOrder(Map<String, Object> param) {
        Map<String, Object> wo = requireWorkOrder(param);
        if (!"RELEASED".equals(wo.get("STATUS"))) {
            throw new IllegalStateException("진행 중(RELEASED)인 작업지시만 계획수량·납기·라인을 바꿀 수 있습니다.");
        }
        workOrderMapper.updateWorkOrder(param);
        return workOrderMapper.selectWorkOrder(param);
    }

    @Override
    @Transactional
    public Object cancelWorkOrder(Map<String, Object> param) {
        Map<String, Object> wo = requireWorkOrder(param);
        if (((Number) wo.get("PRODUCED_QTY")).intValue() > 0) {
            throw new IllegalStateException("생산실적이 있는 작업지시는 취소할 수 없습니다. 보류 후 잔량을 조정하세요.");
        }
        param.put("status", "CANCELED");
        workOrderMapper.updateWorkOrderStatus(param);
        return workOrderMapper.selectWorkOrder(param);
    }

    @Override
    @Transactional
    public Object holdWorkOrder(Map<String, Object> param) {
        Map<String, Object> wo = requireWorkOrder(param);
        if ("HOLD".equals(wo.get("STATUS")) || "CANCELED".equals(wo.get("STATUS"))) {
            throw new IllegalStateException("이미 보류되었거나 취소된 작업지시는 보류할 수 없습니다.");
        }
        Object reason = param.get("holdReason");
        if (reason == null || reason.toString().isBlank()) {
            throw new IllegalArgumentException("보류 사유(holdReason)를 입력하세요.");
        }
        param.put("status", "HOLD");
        workOrderMapper.updateWorkOrderStatus(param);
        return workOrderMapper.selectWorkOrder(param);
    }

    @Override
    @Transactional
    public Object releaseWorkOrder(Map<String, Object> param) {
        Map<String, Object> wo = requireWorkOrder(param);
        if (!"HOLD".equals(wo.get("STATUS"))) {
            throw new IllegalStateException("보류(HOLD) 상태가 아닙니다.");
        }
        param.put("status", "RELEASED");
        param.put("holdReason", null);
        workOrderMapper.updateWorkOrderStatus(param);
        return workOrderMapper.selectWorkOrder(param);
    }

    private Map<String, Object> requireWorkOrder(Map<String, Object> param) {
        Map<String, Object> wo = workOrderMapper.selectWorkOrder(param);
        if (wo == null) {
            throw new IllegalArgumentException("작업지시 없음: " + param.get("woNo"));
        }
        return wo;
    }
}
