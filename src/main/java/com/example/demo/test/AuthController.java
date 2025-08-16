package com.example.demo.test;


import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public record LoginRequest(String username, String password) {}
    public record LoginResponse(Long userId, String username) {}

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest req, HttpSession session) {
        User u = userService.findEnabledUser(req.username());
        if (!userService.matches(req.password(), u.getPasswordHash()))
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");

        // 세션에 저장 (JWT 쓰면 여기서 토큰 발급 로직으로 교체)
        session.setAttribute("USER_ID", u.getId());
        session.setAttribute("USERNAME", u.getUsername());
        return ApiResponse.ok(new LoginResponse(u.getId(), u.getUsername()));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(HttpSession session) {
        session.invalidate();
        return ApiResponse.ok(null);
    }
}