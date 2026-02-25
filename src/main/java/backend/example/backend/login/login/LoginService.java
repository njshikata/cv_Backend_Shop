package backend.example.backend.login.login;

import backend.example.backend.config.jwt.JwtUtil;
import backend.example.backend.entity.User;
import backend.example.backend.login.login.dto.LoginRequest;
import backend.example.backend.login.login.dto.LoginResponse;
import backend.example.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {

        String email = request.getEmail().trim().toLowerCase();

        try {
            // Xác thực email + password
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            email,
                            request.getPassword()
                    )
            );

            User user = userRepository.findByEmail(email)
                    .orElseThrow();

            String token = jwtUtil.generateToken(user.getEmail());

            return LoginResponse.builder()
                    .success(true)
                    .token(token)
                    .fullName(user.getFullName())
                    .email(user.getEmail())
                    .role(user.getRole().name())
                    .message("Đăng nhập thành công!")
                    .build();

        } catch (BadCredentialsException e) {

            return LoginResponse.builder()
                    .success(false)
                    .message("Email hoặc mật khẩu không đúng!")
                    .build();
        }
    }
}
