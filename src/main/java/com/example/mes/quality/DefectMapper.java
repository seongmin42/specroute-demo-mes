package com.example.mes.quality;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DefectMapper {

    int insertDefect(Map<String, Object> param);
    Map<String, Object> selectDefect(Map<String, Object> param);
    int updateDefectDisposition(Map<String, Object> param);
}
