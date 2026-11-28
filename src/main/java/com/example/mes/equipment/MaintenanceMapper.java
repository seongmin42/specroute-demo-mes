package com.example.mes.equipment;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MaintenanceMapper {

    int insertBreakdown(Map<String, Object> param);
    int insertMaintRequest(Map<String, Object> param);
    List<Map<String, Object>> selectMaintHistory(Map<String, Object> param);
}
