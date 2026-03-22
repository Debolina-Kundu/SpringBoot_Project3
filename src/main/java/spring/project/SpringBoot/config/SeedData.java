package spring.project.SpringBoot.config;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import spring.project.SpringBoot.model.Account;
import spring.project.SpringBoot.service.AccountService;
import spring.project.SpringBoot.util.Authority;

@Component
public class SeedData implements CommandLineRunner{
    
    @Autowired
    private AccountService accountService;
    
    @Override
    public void run(String... args) throws Exception {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'run'");

        Account account01 = new Account();
        Account account02 = new Account();


        account01.setEmail("user@gmail.com");
        account01.setPassword("password");
        account01.setAddress("Dumdum");
        account01.setAge(20);
        account02.setDate_of_birth(LocalDate.of(2005, 1, 2));
        account01.setFirstname("User");
        account01.setLastname("user");
        account01.setGender("Male");
        account01.setPhone(4321);
        account01.setAuthorities(Authority.USER.toString());
        accountService.save(account01);

        account02.setEmail("admin@gmail.com");
        account02.setPassword("password");
        account02.setAddress("Kolkata");
        account02.setAge(20);
        account02.setDate_of_birth(LocalDate.of(2005, 1, 1));
        account02.setFirstname("Admin");
        account02.setLastname("admin");
        account02.setGender("Female");
        account02.setPhone(1234);
        //account02.set
        account02.setAuthorities(Authority.ADMIN.toString()+ " " +Authority.USER.toString());
        accountService.save(account02);

    }
}
