package com.example.chatdemo.mapper;


import com.example.chatdemo.DTO.UserDTO;
import com.example.chatdemo.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(User user);
    User toEntity(UserDTO dto);
}

