package com.example.crud.service;


import com.example.crud.common.AjaxResult;

public interface AuthService {
    AjaxResult login(String username, String password);

    AjaxResult register(String username, String password);
}