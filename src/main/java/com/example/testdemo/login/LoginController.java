package com.example.testdemo.login;

import com.example.testdemo.service.LoginService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        boolean success = loginService.authenticate(request.username(), request.password());
        if (success) {
            return ResponseEntity.ok(new LoginResponse(true, "登录成功"));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new LoginResponse(false, "用户名或密码错误"));
    }

    public record LoginRequest(String username, String password) {
    }

    public record LoginResponse(boolean success, String message) {
    }
}
