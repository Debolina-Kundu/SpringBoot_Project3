package spring.project.SpringBoot.payload.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class UserLoginDTO {
    
    @Email
    @Schema(description = "Email Address", example = "example@gmail.com", requiredMode = RequiredMode.REQUIRED)
    private String email;

    @Size(min = 6, max = 15)
    @Schema(description = "Password", example = "Password@12", requiredMode = RequiredMode.REQUIRED, minLength = 6, maxLength = 15)
    private String password;
}
