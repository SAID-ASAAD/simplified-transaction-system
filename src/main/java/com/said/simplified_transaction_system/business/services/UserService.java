package com.said.simplified_transaction_system.business.services;

import com.said.simplified_transaction_system.business.dtos.UserRequestDto;
import com.said.simplified_transaction_system.business.dtos.UserResponseDto;
import com.said.simplified_transaction_system.business.exceptions.ConflictWithDataAlreadyRegisteredException;
import com.said.simplified_transaction_system.business.exceptions.MissingDataException;
import com.said.simplified_transaction_system.business.exceptions.ResourceNotFoundException;
import com.said.simplified_transaction_system.business.mappers.UserMapper;
import com.said.simplified_transaction_system.infrastructure.entities.User;
import com.said.simplified_transaction_system.infrastructure.entities.Wallet;
import com.said.simplified_transaction_system.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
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
        try{
            User newUser = userRepository.save(userMapper.toUserEntity(userRequest));
            createWallet(new Wallet(null, null, newUser));
            return userMapper.toUserResponse(newUser);
        }
        catch (NullPointerException e) {
            throw new MissingDataException("Ensure that all necessary data has been provided. " +
                    "firstName, lastName, cpfCnpj, email, password and userType");
        }
        catch (DataIntegrityViolationException e) {
            throw new ConflictWithDataAlreadyRegisteredException(
            "Email and cpf-cnpj must be unique for each user in the system.");
        }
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
                userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id)));
    }

    public void deleteUserById(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        else {
            userRepository.deleteById(id);
        }
    }
}
