package com.example.mes.equipment;

import com.example.mes.common.IdGenerator;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentMapper equipmentMapper;
    private final MaintenanceMapper maintenanceMapper;
    private final IdGenerator idGenerator;

    public EquipmentServiceImpl(EquipmentMapper equipmentMapper, MaintenanceMapper maintenanceMapper, IdGenerator idGenerator) {
        this.equipmentMapper = equipmentMapper;
        this.maintenanceMapper = maintenanceMapper;
        this.idGenerator = idGenerator;
    }

    @Override
    @Transactional(readOnly = true)
    public Object getEquipmentStatus(Map<String, Object> param) {
        return equipmentMapper.selectEquipment(param);
    }

    @Override
    @Transactional
    public Object reportBreakdown(Map<String, Object> param) {
        param.put("bdId", idGenerator.next("BD"));
        param.put("eqpStatus", "DOWN");
        equipmentMapper.updateEquipmentStatus(param);
        maintenanceMapper.insertBreakdown(param);
        return param;
    }

    @Override
    @Transactional
    public Object requestMaintenance(Map<String, Object> param) {
        param.put("reqId", idGenerator.next("MR"));
        param.putIfAbsent("reqType", "PM");
        maintenanceMapper.insertMaintRequest(param);
        return param;
    }

    @Override
    @Transactional(readOnly = true)
    public Object searchMaintenanceHistory(Map<String, Object> param) {
        return maintenanceMapper.selectMaintHistory(param);
    }
}
