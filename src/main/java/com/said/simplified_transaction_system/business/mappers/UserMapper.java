package com.said.simplified_transaction_system.business.mappers;

import com.said.simplified_transaction_system.business.dtos.UserRequestDto;
import com.said.simplified_transaction_system.business.dtos.UserResponseDto;
import com.said.simplified_transaction_system.infrastructure.entities.User;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDto toUserResponse(User userEntity);
    User toUserEntity(UserRequestDto userRequest);
}
