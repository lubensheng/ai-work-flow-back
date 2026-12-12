package com.example.aiworkflowback.User.Controller;

import com.example.aiworkflowback.Message;
import com.example.aiworkflowback.User.Model.Dto.UserDto;
import com.example.aiworkflowback.User.Model.Entity.UserEntity;
import com.example.aiworkflowback.User.Service.impl.UserServiceImpl;
import com.example.aiworkflowback.utils.HttpPublicHeaderStringConstants;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
public class RegisterController {

  @Resource
  UserServiceImpl userService;

  @PostMapping("/regiter")
  public Message<UserDto> register(@RequestBody UserDto user) {
    return this.userService.register(user);
  }

  @PostMapping("/updateUserInfo")
  public Message<UserDto> updateUserInfo(@RequestBody UserDto user) {
    return this.userService.updateUserInfo(user);
  }

  @PostMapping("/logout")
  public Message<String> logout(@RequestHeader(HttpPublicHeaderStringConstants.tokenHeaderName) String token) {
    return this.userService.logout(token);
  }
}
