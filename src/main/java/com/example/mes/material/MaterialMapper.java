package com.example.mes.material;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MaterialMapper {

    List<Map<String, Object>> selectStockList(Map<String, Object> param);
    int updateStockQty(Map<String, Object> param);
    int insertMaterialTx(Map<String, Object> param);
}
