package spring.project.SpringBoot.payload.auth;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountDTO {
    
    @Email
    @Schema(description = "Email Address", example = "example@gmail.com", requiredMode = RequiredMode.REQUIRED)
    private String email;

    @Size(min = 6, max = 15)
    @Schema(description = "Password", example = "Password@12", requiredMode = RequiredMode.REQUIRED, minLength = 6, maxLength = 15)
    private String password;

    @Schema(description = "First Name", example = "First Name", requiredMode = RequiredMode.REQUIRED)
    private String first_name;

    @Schema(description = "Last Name", example = "Last Name", requiredMode = RequiredMode.REQUIRED)
    private String last_name;

    private String address;
    private String gender;
    private LocalDate date_of_birth;
    //private String photo;
    private int age;
    private int phone;
}
