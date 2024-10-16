package com.easylive.admin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: yudaxian
 * @Description: 测试Controller
 * @DateTime: 2024/10/15 22:19
 **/
@RestController
public class TestController {
    @GetMapping("/test")
    public String test() {
        return "Admin Hello, World!";
    }
}
