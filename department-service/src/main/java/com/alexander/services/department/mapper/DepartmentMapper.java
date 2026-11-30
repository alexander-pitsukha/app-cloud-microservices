package com.alexander.services.department.mapper;

import com.alexander.services.department.entity.Department;
import com.alexander.services.library.dto.DepartmentDto;
import com.alexander.services.library.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DepartmentMapper extends BaseMapper<Department, DepartmentDto> {

    List<DepartmentDto> toDtos(List<Department> departments);

}
