package com.example.chatdemo.mapper;

import com.example.chatdemo.DTO.RoleDTO;
import com.example.chatdemo.model.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleDTO toDTO(Role role);
    Role toEntity(RoleDTO dto);
}
