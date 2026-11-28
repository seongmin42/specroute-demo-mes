package com.example.mes.material;

import com.example.mes.common.IdGenerator;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MaterialServiceImpl implements MaterialService {

    private final MaterialMapper materialMapper;
    private final IdGenerator idGenerator;

    public MaterialServiceImpl(MaterialMapper materialMapper, IdGenerator idGenerator) {
        this.materialMapper = materialMapper;
        this.idGenerator = idGenerator;
    }

    @Override
    @Transactional(readOnly = true)
    public Object getMaterialStock(Map<String, Object> param) {
        return materialMapper.selectStockList(param);
    }

    @Override
    @Transactional
    public Object issueMaterial(Map<String, Object> param) {
        param.put("txId", idGenerator.next("MT"));
        param.put("txType", "ISSUE");
        param.put("deltaQty", -toInt(param.get("qty")));
        materialMapper.updateStockQty(param);
        materialMapper.insertMaterialTx(param);
        return param;
    }

    @Override
    @Transactional
    public Object returnMaterial(Map<String, Object> param) {
        param.put("txId", idGenerator.next("MT"));
        param.put("txType", "RETURN");
        param.put("deltaQty", toInt(param.get("qty")));
        materialMapper.updateStockQty(param);
        materialMapper.insertMaterialTx(param);
        return param;
    }

    private static int toInt(Object v) {
        return v == null ? 0 : Integer.parseInt(String.valueOf(v));
    }
}
