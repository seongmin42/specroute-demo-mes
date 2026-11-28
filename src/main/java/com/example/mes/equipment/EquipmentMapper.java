package com.example.mes.equipment;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EquipmentMapper {

    Map<String, Object> selectEquipment(Map<String, Object> param);
    int updateEquipmentStatus(Map<String, Object> param);
}
