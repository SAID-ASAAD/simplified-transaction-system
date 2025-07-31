package com.said.simplified_transaction_system.business.dtos;

import com.said.simplified_transaction_system.infrastructure.enums.UserType;


public record UserResponseDto(Long id,
                              String fullName,
                              String cpfCnpj,
                              String email,
                              UserType userType) {
}
