package com.example.demospb.service;

import com.example.demospb.dto.UserDTO;
import com.example.demospb.model.User;
import com.example.demospb.repository.IUserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.deser.impl.TypeWrappedDeserializer;

import java.util.List;

@Service
@Transactional
public class UserService {
    @Autowired
    private IUserRepository userRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<UserDTO> getAllUsers() {
        List<User> userList = userRepo.findAll();
        return modelMapper.map(userList, new TypeToken<List<UserDTO>>(){}.getType());
    }

    public UserDTO createUser(UserDTO userDTO){
        userRepo.save(modelMapper.map(userDTO, User.class));
        return userDTO;
    }

    public UserDTO updateUser(UserDTO userDTO) {
        userRepo.save(modelMapper.map(userDTO, User.class));
        return userDTO;
    }

    public String deleteUser(Integer id) {
        userRepo.deleteById(id);
        return "User with id " + id + " deleted successfully";
    }

}
