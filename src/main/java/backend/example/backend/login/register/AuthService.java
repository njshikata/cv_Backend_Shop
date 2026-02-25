package backend.example.backend.login.register;

import backend.example.backend.ENUMS.UserRole;
import backend.example.backend.entity.User;
import backend.example.backend.login.register.dto.RegisterRequest;
import backend.example.backend.login.register.dto.RegisterResponse;
import backend.example.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterResponse register(RegisterRequest request) {

        // Chuẩn hoá email (tránh trùng do viết hoa)
        String email = request.getEmail().trim().toLowerCase();

        // Kiểm tra email đã tồn tại
        if (userRepository.existsByEmail(email)) {
            return RegisterResponse.builder()
                    .success(false)
                    .message("Email đã được sử dụng!")
                    .build();
        }

        User user = User.builder()
                .fullName(request.getFullName().trim())
                .email(email)
                .password(passwordEncoder.encode(request.getPassword())) // BCrypt
                .phone(request.getPhone() == null ? null : request.getPhone().trim())
                .role(UserRole.ROLE_USER)
                .isActive(true)
                .build();

        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .success(true)
                .id(savedUser.getId())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().name())
                .message("Đăng ký thành công!")
                .build();
    }
}