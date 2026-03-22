package com.shubham.mishra.jwt_asymetric.restApi;

import com.shubham.mishra.jwt_asymetric.dtos.LoginRequest;
import com.shubham.mishra.jwt_asymetric.security.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/")
public class AuthController {
    private final JWTUtil jwtUtil;

    @PostMapping("login")
    public String login(@RequestBody LoginRequest loginRequest){
        // Here you can validate this from your user db
        if("admin".equals(loginRequest.userName())
                && "password".equals(loginRequest.password())){

            return jwtUtil.generateToken(loginRequest.userName());
        }
        throw new RuntimeException("Invalid credentials");
    }
}
