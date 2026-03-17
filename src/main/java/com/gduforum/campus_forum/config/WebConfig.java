package com.gduforum.campus_forum.config;

import com.gduforum.campus_forum.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")//拦截所有路径
                .excludePathPatterns(   //排除不需要拦截的路径
                        "/",
                        "/login",
                        "/register"
                );
    }
}
