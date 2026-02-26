package com.example.chatdemo.services;

import com.example.chatdemo.DTO.RoleDTO;
import java.util.List;

public interface RoleService {
    RoleDTO getRoleById(Long id);
    RoleDTO getRoleByName(String name);
    List<RoleDTO> getAllRoles();
    RoleDTO createRole(RoleDTO roleDTO);
}
