package com.example.store.mappers;

import org.mapstruct.Mapper;

import com.example.store.dtos.UserDto;
import com.example.store.models.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
}
