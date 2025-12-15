package com.example.librart_server.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@CrossOrigin // 允许跨域（这句非常重要！否则前端访问会被拦截）
public class UserController {

    @GetMapping("/list")
    public List<String> list() {
        return Arrays.asList("张三", "李四", "王五");
    }
}
