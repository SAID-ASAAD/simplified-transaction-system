package com.said.simplified_transaction_system.business.dtos;

import com.said.simplified_transaction_system.infrastructure.enums.UserType;

public record UserRequestDto(Long id,
                             String firstName,
                             String lastName,
                             String cpfCnpj,
                             String email,
                             String password,
                             UserType userType) {
}
