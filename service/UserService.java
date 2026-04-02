package com.emir.usersystem.service;

import com.emir.usersystem.Dto.Request;
import com.emir.usersystem.Dto.Response;
import com.emir.usersystem.mapper.userMapper;
import com.emir.usersystem.repository.UserRepository;
import com.emir.usersystem.user.User;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    private final UserRepository userRepository;
    private final userMapper userMapper;

    public UserService(UserRepository userRepository, userMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<Response> getusers() {
        return userMapper.toAllofThem(userRepository.findAllByOrderByNameAsc());
    }

    public Response getuser(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("USER NOT FOUND"));
        return userMapper.toResponse(user);
    }
    public Response adduser(Request request) {
        User takerequest = userMapper.toRequest(request);
        User save = userRepository.save(takerequest);
        Response giveresponse = userMapper.toResponse(save);
        return giveresponse;
    }

    public Response updateuser(Request request, Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("USER NOT FOUND"));
        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setMail(request.getMail());
        User save = userRepository.save(user);
        return userMapper.toResponse(save);
    }

    public void deleteuser(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("USER NOT FOUND"));
        userRepository.deleteById(id);
    }
}
