package com.gduforum.campus_forum.controller;

import com.gduforum.campus_forum.entity.User;
import com.gduforum.campus_forum.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    //注入
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/register")
    public String showRegisterPage(){
        return "register";
    }

    //获取表单数据
    @PostMapping("register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email,
            @RequestParam String studentId,
            Model model
    ){
        User existingUser = userRepository.findByUsername(username);
        if (existingUser !=null){
            model.addAttribute("error","用户名已存在");
            return "register";
        }
        User existingEmail = userRepository.findByEmail(email);
        if (existingEmail!=null){
            model.addAttribute("error","邮箱已被注册");
            return "register";
        }

        //创建新用户（密码未加密）
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setStudentId(studentId);
        user.setAvatar("/default-avatar.png");
        user.setRole(1);

        //保存到数据库
        int result = userRepository.save(user);
        if (result>0){
            //注册成功，重定向到登录页
            return "redirect/login";
        } else {
            model.addAttribute("error","注册失败，请稍后重试");
            return "register";
        }
    }


    //登录页面
    @GetMapping("/login")
    public String showLoginPage(){
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session,
                            Model model){
        //根据用户名查询用户
        User user =userRepository.findByUsername(username);
        if (user == null){
            model.addAttribute("error","用户名或密码错误");
            return "login";
        }

        if (!user.getPassword().equals(password)){
            model.addAttribute("error","用户名或密码错误");
            return "login";
        }

        session.setAttribute("loginUser",user);

        return "redirect:/";
    }

    //登出功能

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }



    //定位到首页
    @GetMapping("/")
    public String index(){
        return "index";
    }




    @GetMapping("/user/{id}")
    public String getUserById(@PathVariable Integer id, Model model){
        User user = userRepository.findById(id);

        model.addAttribute("user",user);

        return "user_detail";
    }
}
