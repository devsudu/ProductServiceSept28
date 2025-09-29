package dev.sudu.productservicesept28.dtos;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
public class LoginResponseDto {
    private String token;
    private String email;
    private Long expiryAt;
    private Boolean isLoggedIn;
}
