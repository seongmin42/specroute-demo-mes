package com.example.mes.quality;

import com.example.mes.common.IdGenerator;
import com.example.mes.workorder.WorkOrderMapper;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class QualityServiceImpl implements QualityService {

    private final InspectionMapper inspectionMapper;
    private final DefectMapper defectMapper;
    private final WorkOrderMapper workOrderMapper;
    private final IdGenerator idGenerator;

    public QualityServiceImpl(InspectionMapper inspectionMapper, DefectMapper defectMapper, WorkOrderMapper workOrderMapper, IdGenerator idGenerator) {
        this.inspectionMapper = inspectionMapper;
        this.defectMapper = defectMapper;
        this.workOrderMapper = workOrderMapper;
        this.idGenerator = idGenerator;
    }

    @Override
    @Transactional
    public Object registerInspection(Map<String, Object> param) {
        param.put("inspId", idGenerator.next("IN"));
        inspectionMapper.insertInspection(param);
        return param;
    }

    @Override
    @Transactional(readOnly = true)
    public Object searchInspections(Map<String, Object> param) {
        return inspectionMapper.selectInspectionList(param);
    }

    @Override
    @Transactional
    public Object reportDefect(Map<String, Object> param) {
        param.put("defectId", idGenerator.next("DF"));
        defectMapper.insertDefect(param);
        return defectMapper.selectDefect(param);
    }

    @Override
    @Transactional
    public Object dispositionDefect(Map<String, Object> param) {
        Map<String, Object> defect = defectMapper.selectDefect(param);
        if (defect == null || "CLOSED".equals(defect.get("STATUS"))) {
            throw new IllegalStateException("처리할 수 없는 불량입니다.");
        }
        defectMapper.updateDefectDisposition(param);
        if ("REWORK".equals(param.get("disposition"))) {
            // 재작업이면 불량 수량만큼 재작업 작업지시를 새로 낸다
            Map<String, Object> rework = new HashMap<>();
            rework.put("woNo", idGenerator.next("WO"));
            rework.put("woType", "REWORK");
            rework.put("refDefectId", defect.get("DEFECT_ID"));
            rework.put("planQty", defect.get("DEFECT_QTY"));
            rework.put("itemCd", param.get("itemCd"));
            rework.put("lineCd", param.get("lineCd"));
            workOrderMapper.insertWorkOrder(rework);
        }
        return defectMapper.selectDefect(param);
    }
}
