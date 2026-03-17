package com.gduforum.campus_forum.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {
    //在控制器方法之前执行  @return true:放行 false:拦截


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获取新的session
        HttpSession session = request.getSession(false);
        //判断用户是否登录(session中是否还有loginUser)
        if (session !=null && session.getAttribute("loginUser")!=null){
            return true;
        }
        //未登录，重定向到登录页
        response.sendRedirect(request.getContextPath()+"/login");
        return false;
    }
}
