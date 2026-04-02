package com.emir.usersystem.mapper;

import com.emir.usersystem.Dto.Request;
import com.emir.usersystem.Dto.Response;
import com.emir.usersystem.user.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface userMapper {
    User toRequest(Request request);
    Response toResponse(User user);
    List<Response> toAllofThem(List<User> userList);
}
