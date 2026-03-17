package com.gduforum.campus_forum;

import com.gduforum.campus_forum.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello,广小金论坛!";
    }

}
