package spring.project.SpringBoot.controller;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import spring.project.SpringBoot.model.Account;
import spring.project.SpringBoot.payload.auth.AccountDTO;
import spring.project.SpringBoot.payload.auth.AccountViewDTO;
import spring.project.SpringBoot.payload.auth.TokenDTO;
import spring.project.SpringBoot.payload.auth.UserLoginDTO;
import spring.project.SpringBoot.service.AccountService;
import spring.project.SpringBoot.service.TokenService;
import spring.project.SpringBoot.util.AccountError;
import spring.project.SpringBoot.util.AccountSuccess;
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Auth Controller", description = "Controller for Account Management")
@Slf4j 
public class AuthController {
    
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AccountService accountService;

    @PostMapping("/token")
    //@ResponseBody
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<TokenDTO> token(@Valid @RequestBody UserLoginDTO userLogin) throws AuthenticationException {

        try {
            Authentication authentication = authenticationManager
            .authenticate(
                new UsernamePasswordAuthenticationToken(userLogin.getEmail(), userLogin.getPassword()));
                return ResponseEntity.ok(new TokenDTO(tokenService.generateToken(authentication)));
            
        } catch (Exception e) {
            log.debug(AccountError.TOKEN_GENERATION_ERROR.toString() + ": " + e.getMessage());
            return new ResponseEntity<>(new TokenDTO(null), HttpStatus.BAD_REQUEST);
        }

    }

    /*Adding a new user */

    @PostMapping(value = "/users/add", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add a new user")
    @ApiResponse(responseCode = "400", description = "Please enter a vaild email and password length between 6 to 15 characters")
    @ApiResponse(responseCode = "200", description = "Account added")
    public ResponseEntity<String> addUser(@Valid @RequestBody AccountDTO accountDTO){

        try{
            Account account = new Account();
            account.setEmail(accountDTO.getEmail());
            account.setPassword(accountDTO.getPassword());
            account.setFirstname(accountDTO.getFirst_name());
            account.setLastname(accountDTO.getLast_name());
            account.setAge(accountDTO.getAge());
            account.setDate_of_birth(accountDTO.getDate_of_birth());
            account.setAddress(accountDTO.getAddress());
            account.setGender(accountDTO.getGender());
            account.setPhone(accountDTO.getPhone());
            accountService.save(account);
            return ResponseEntity.ok(AccountSuccess.ACCOUNT_ADDED.toString());

        }catch (Exception e) {

            log.debug(AccountError.ADD_ACCOUNT_ERROR.toString() + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add account");
        }
    }

    /* View all account present in the system */

    @GetMapping(value = "/users", produces = "application/json")
    @ApiResponse(responseCode = "200", description = "List of users")
    @ApiResponse(responseCode = "401", description = "Token missing")
    @ApiResponse(responseCode = "403", description = "Token error")
    @SecurityRequirement(name = "Demo API")
    @Operation(summary = "List user api")
    public List<AccountViewDTO> Users() {

        List<AccountViewDTO> accounts = new ArrayList<>();
        for (Account account : accountService.findAll()) {
                accounts.add(new AccountViewDTO(account.getId(), account.getEmail(), account.getAuthorities(), account.getFirstname(), account.getLastname(), account.getAddress(), account.getGender(), account.getDate_of_birth(), account.getAge(),  account.getPhone()));
            }
        
        return accounts;
    }
}
