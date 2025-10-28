package vti.dtn.auth_service.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class RegisterResponse {
    private int status;
    private String message;
}
