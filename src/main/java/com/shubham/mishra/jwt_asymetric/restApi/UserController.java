package com.shubham.mishra.jwt_asymetric.restApi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/")
public class UserController {

    @GetMapping("getUserIds")
    public List<String> getUserIds(){
        return List.of("userId1","userId2");
    }
}
