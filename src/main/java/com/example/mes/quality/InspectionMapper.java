package com.example.mes.quality;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InspectionMapper {

    int insertInspection(Map<String, Object> param);
    List<Map<String, Object>> selectInspectionList(Map<String, Object> param);
}
