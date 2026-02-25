package backend.example.backend.login.register.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    private boolean success;
    private Long id;
    private String fullName;
    private String email;
    private String role;
    private String message;
}
