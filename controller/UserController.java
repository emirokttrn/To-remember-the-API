package com.emir.usersystem.controller;

import com.emir.usersystem.Dto.Request;
import com.emir.usersystem.Dto.Response;
import com.emir.usersystem.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/API/V1")
public class UserController {
private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<List<Response>> getallusers()
    {
        List<Response> getusers = userService.getusers();
        return ResponseEntity.ok().body(getusers);
    }
    @GetMapping("get-user/{id}")
    public ResponseEntity<Response> getuser(@PathVariable Integer id)
    {
        Response getuser = userService.getuser(id);
        return ResponseEntity.ok().body(getuser);
    }
    @PostMapping("/add-user")
    public ResponseEntity<Response> adduser(@Validated @RequestBody Request request)
    {
        Response adduser = userService.adduser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(adduser);
    }
    @PutMapping("/update-user")
    public ResponseEntity<Response> upadeteuser(@Validated @RequestBody Request request , @PathVariable Integer id)
    {
        Response updateuser = userService.updateuser(request,id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(updateuser);
    }
    @DeleteMapping("/delete-user")
    public ResponseEntity<?> deleteuser(@PathVariable Integer id)
    {
        userService.deleteuser(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
