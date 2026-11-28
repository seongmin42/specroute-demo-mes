package com.example.mes.production;

import com.example.mes.common.IdGenerator;
import com.example.mes.workorder.WorkOrderMapper;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductionResultServiceImpl implements ProductionResultService {

    private final ProdResultMapper prodResultMapper;
    private final WorkOrderMapper workOrderMapper;
    private final IdGenerator idGenerator;

    public ProductionResultServiceImpl(ProdResultMapper prodResultMapper, WorkOrderMapper workOrderMapper, IdGenerator idGenerator) {
        this.prodResultMapper = prodResultMapper;
        this.workOrderMapper = workOrderMapper;
        this.idGenerator = idGenerator;
    }

    @Override
    @Transactional
    public Object reportProduction(Map<String, Object> param) {
        param.put("resultId", idGenerator.next("PR"));
        prodResultMapper.insertProdResult(param);
        workOrderMapper.updateProducedQty(param);
        return prodResultMapper.selectProdResult(param);
    }

    @Override
    @Transactional
    public Object correctProduction(Map<String, Object> param) {
        Map<String, Object> before = prodResultMapper.selectProdResult(param);
        if (before == null) {
            throw new IllegalArgumentException("실적 없음: " + param.get("resultId"));
        }
        if (param.get("correctReason") == null) {
            throw new IllegalArgumentException("정정 사유(correctReason)는 필수입니다.");
        }
        prodResultMapper.updateProdResult(param);
        param.put("woNo", before.get("WO_NO"));
        workOrderMapper.updateProducedQty(param);
        return prodResultMapper.selectProdResult(param);
    }

    @Override
    @Transactional(readOnly = true)
    public Object searchProductionResults(Map<String, Object> param) {
        return prodResultMapper.selectProdResultList(param);
    }
}
