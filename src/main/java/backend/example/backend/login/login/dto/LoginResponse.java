package backend.example.backend.login.login.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private boolean success;
    private String token;
    private String fullName;
    private String email;
    private String role;
    private String message;
}
