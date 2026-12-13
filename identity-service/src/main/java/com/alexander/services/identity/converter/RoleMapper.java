package com.alexander.services.identity.converter;

import com.alexander.services.identity.dto.RoleDto;
import com.alexander.services.identity.dto.UserDto;
import com.alexander.services.identity.entity.Role;
import com.alexander.services.identity.entity.User;
import com.alexander.services.library.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import org.springframework.util.ObjectUtils;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RoleMapper extends BaseMapper<Role, RoleDto> {

    @Mapping(target = "name", expression = "java(\"ROLE_\" + role.getName())")
    @Mapping(target = "users", ignore = true)
    Role toEntity(RoleDto roleDto);

    @Mapping(target = "role", ignore = true)
    UserDto toDto(User user);

    @Named("addRolePrefix")
    default String addRolePrefix(String name) {
        if (ObjectUtils.isEmpty(name)) {
            return null;
        }
        return name.startsWith("ROLE_") ? name : "ROLE_" + name;
    }

}
