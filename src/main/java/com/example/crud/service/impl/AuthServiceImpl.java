package com.example.crud.service.impl;


import com.example.crud.common.AjaxResult;
import com.example.crud.entity.User;
import com.example.crud.mapper.UserMapper;
import com.example.crud.service.AuthService;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;

    public AuthServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

//    @Override
//    public String login(String username, String password) {
//        if (username == null || password == null) {
//            return "请输入用户名和密码！";
//        }
//
//        String passwordQuery = userMapper.queryPasswordByUsername(username);
//        if (passwordQuery == null) {
//            return "用户不存在或者数据库里面密码为空！";
//        } else if (password.equals(passwordQuery)) {
//            StpUtil.login(username);
//            return "密码正确，登录成功！";
//        } else {
//            return "密码错误，登录失败！";
//        }
//    }
    //ajax
@Override
public AjaxResult login(String username, String password) {
    if (username == null || password == null) {
        return AjaxResult.error("请输入用户名和密码！");
    }

    String passwordQuery = userMapper.queryPasswordByUsername(username);
    if (passwordQuery == null) {
        return AjaxResult.error("用户不存在或者数据库里面密码为空！");
    } else if (password.equals(passwordQuery)) {
        StpUtil.login(username);
        return AjaxResult.success("密码正确，登录成功！", StpUtil.getTokenSession());
    } else {
        return AjaxResult.error("密码错误，登录失败！");
    }
}

@Override
public AjaxResult register(String username, String password) {
    if (username == null || password == null) {
        return AjaxResult.error("请输入用户名和密码！");
    }

    Integer count = userMapper.countByUsername(username);
    if (count != null && count > 0) {
        return AjaxResult.error("用户名已存在！");
    }

    User user = new User();
    user.setUsername(username);
    user.setPassword(password);
    Integer result = userMapper.insert(user);

    if (result == 1) {
        return AjaxResult.success("注册成功！");
    } else {
        return AjaxResult.error("注册失败！");
    }
}
}

