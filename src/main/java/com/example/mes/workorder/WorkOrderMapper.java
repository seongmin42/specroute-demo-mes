package com.example.mes.workorder;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WorkOrderMapper {

    int insertWorkOrder(Map<String, Object> param);
    Map<String, Object> selectWorkOrder(Map<String, Object> param);
    List<Map<String, Object>> selectWorkOrderList(Map<String, Object> param);
    int updateWorkOrder(Map<String, Object> param);
    int updateWorkOrderStatus(Map<String, Object> param);
    int updateProducedQty(Map<String, Object> param);
}
