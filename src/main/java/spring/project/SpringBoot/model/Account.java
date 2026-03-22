package spring.project.SpringBoot.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@ToString
@NoArgsConstructor
public class Account {
    
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    private long id;
    //@Column(unique = true)
    /*private String first_name;
    private String last_name;
    private String address;
    private String dob;
    private String email;
    private String password;*/
    private String authorities;
    @Email(message = "Invalid email")
    @NotEmpty(message = "Email missing")
    private String email;
    @NotEmpty(message = "Password missing")
    private String password;
    @NotEmpty(message = "Firstname missing")
    private String firstname;
    @NotEmpty(message = "Lastname missing")
    private String lastname;
    private String gender;
    @Min(value = 18)
    @Max(value = 99)
    private int age;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date_of_birth;
    //private String photo;
    private String address;
    private LocalDateTime createdAt; //A date representing when this document was created
    private LocalDateTime updatedAt;
    private int phone;

}
