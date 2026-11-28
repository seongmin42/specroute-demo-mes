package com.example.mes.production;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProdResultMapper {

    int insertProdResult(Map<String, Object> param);
    Map<String, Object> selectProdResult(Map<String, Object> param);
    int updateProdResult(Map<String, Object> param);
    List<Map<String, Object>> selectProdResultList(Map<String, Object> param);
}
