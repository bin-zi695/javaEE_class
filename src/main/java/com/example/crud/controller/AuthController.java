package com.example.crud.controller;

import com.example.crud.common.AjaxResult;
//import com.example.crud.entity.User;
//import com.example.crud.mapper.UserMapper;
import com.example.crud.service.AuthService;
import org.springframework.web.bind.annotation.*;



//@RestController
//@RequestMapping("/user")
//public class AuthController {
//    private final UserMapper userMapper;
//    public AuthController(UserMapper userMapper) {
//        this.userMapper = userMapper;
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestBody User user) {
//
//        String username = user.getUsername();
//        String password = user.getPassword();
//
//        if (username == null || password == null) {
//            return "请输入用户名和密码！";
//        }
//
//        String passwordQuery = userMapper.queryPasswordByUsername(username);
//
//        if (passwordQuery == null) {
//            return "用户不存在或者数据库里面密码为空！";
//        } else if (password.equals(passwordQuery)) {
//            return "密码正确，登录成功！";
//        } else {
//            return "密码错误，登录失败！";
//        }
//    }
//}

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    AjaxResult login(String username, String password) {
        return authService.login(username, password);
    }

    @PostMapping("/register")
    AjaxResult register(String username, String password) {
        return authService.register(username, password);
    }
}
