package dev.sudu.productservicesept28.common;

import dev.sudu.productservicesept28.dtos.LoginResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AuthCommon {
    @Autowired
    private RestTemplate restTemplate;

    public Boolean checkToken(String token) {
        ResponseEntity<LoginResponseDto> responseEntity = restTemplate.getForEntity("http://localhost:9001/users/validate/" + token, LoginResponseDto.class);
        System.out.println(">>>>>---"+responseEntity.toString());
        return responseEntity.getBody() != null;
    }
}
