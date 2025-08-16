package com.example.demo.test;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // /login → templates/login.html
        registry.addViewController("/login").setViewName("login");
        // 루트 페이지(선택)
        registry.addViewController("/").setViewName("index");
    }
}