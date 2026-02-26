package com.example.chatdemo.services.impl;

import com.example.chatdemo.DTO.RoleDTO;
import com.example.chatdemo.mapper.RoleMapper;
import com.example.chatdemo.model.Role;
import com.example.chatdemo.repository.RoleRepository;
import com.example.chatdemo.services.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public RoleServiceImpl(RoleRepository roleRepository,
                           RoleMapper roleMapper) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
    }

    @Override
    public RoleDTO getRoleById(Long id) {
        return roleRepository.findById(id)
                .map(roleMapper::toDTO)
                .orElse(null);
    }

    @Override
    public RoleDTO getRoleByName(String name) {
        Role role = roleRepository.findByName(name);
        return role != null ? roleMapper.toDTO(role) : null;
    }

    @Override
    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RoleDTO createRole(RoleDTO roleDTO) {
        Role role = roleMapper.toEntity(roleDTO);
        Role saved = roleRepository.save(role);
        return roleMapper.toDTO(saved);
    }
}
