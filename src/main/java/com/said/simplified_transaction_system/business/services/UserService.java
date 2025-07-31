package com.said.simplified_transaction_system.business.services;

import com.said.simplified_transaction_system.business.dtos.UserRequestDto;
import com.said.simplified_transaction_system.business.dtos.UserResponseDto;
import com.said.simplified_transaction_system.business.mappers.UserMapper;
import com.said.simplified_transaction_system.infrastructure.entities.User;
import com.said.simplified_transaction_system.infrastructure.entities.Wallet;
import com.said.simplified_transaction_system.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final WalletService walletService;

    public UserResponseDto createUser(UserRequestDto userRequest){
        User newUser = userRepository.save(userMapper.toUserEntity(userRequest));
        createWallet(new Wallet(null, null, newUser));
        return userMapper.toUserResponse(newUser);
    }

    private void createWallet(Wallet walletEntity){
        walletService.createWallet(walletEntity);
    }

    public List<UserResponseDto> getAllUsers() {
       List<User> list = userRepository.findAll();
       List<UserResponseDto> responseList = new ArrayList<>();
        for(User x : list) {
            UserResponseDto y = userMapper.toUserResponse(x);
            responseList.add(y);
        }
        return responseList;
    }

    public UserResponseDto getUserById(Long id) {
        return userMapper.toUserResponse(
                userRepository.findById(id).orElseThrow());
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
}
