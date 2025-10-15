package com.example.userclient.controller;

import com.example.userclient.dto.UserDTO;
import com.example.userclient.dto.UserWithCarsDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "user-service", url = "http://localhost:8080")
public interface UserClient {

    @GetMapping("/users")
    List<UserDTO> getAllUsers();

    @GetMapping("/users/{id}")
    UserDTO getUserById(@PathVariable Long id);

    @PostMapping("/users")
    UserDTO createUser(@RequestBody UserDTO user);

    @PutMapping("/users/{id}")
    UserDTO updateUser(@PathVariable Long id, @RequestBody UserDTO user);

    @DeleteMapping("/users/{id}")
    void deleteUser(@PathVariable Long id);

    @GetMapping("/users/{id}/cars")
    UserWithCarsDTO getUserWithCars(@PathVariable("id") Long id);
}
