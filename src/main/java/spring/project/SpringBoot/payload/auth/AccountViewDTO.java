package spring.project.SpringBoot.payload.auth;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountViewDTO {
    
    private long id;
    private String email;
    //private String password;
    private String authorities;
    private String first_name;
    private String last_name;
    private String address;
    private String gender;
    private LocalDate date_of_birth;
    //private String photo;
    private int age;
    //private LocalDateTime createdAt; //A date representing when this document was created
    //private LocalDateTime updatedAt;
    private int phone;

}
