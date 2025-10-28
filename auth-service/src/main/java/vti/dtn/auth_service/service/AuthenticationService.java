package vti.dtn.auth_service.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vti.dtn.auth_service.dto.request.LoginRequest;
import vti.dtn.auth_service.dto.response.LoginResponse;
import vti.dtn.auth_service.repo.UserRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;

    public LoginResponse login(LoginRequest loginRequest){
        //TODO : IMPLEMENT LOGIN LOGIC
        return null;
    }

    public LoginResponse refreshToken(String authHeader){
        //TODO : IMPLEMENT refresh token LOGIC
        return null;
    }
    public LoginResponse veifyToken(String authHeader){
        //TODO : IMPLEMENT verify token LOGIC
        return null;
    }
}
