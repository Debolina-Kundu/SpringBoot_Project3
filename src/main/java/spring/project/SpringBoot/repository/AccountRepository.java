package spring.project.SpringBoot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import spring.project.SpringBoot.model.Account;

public interface AccountRepository extends JpaRepository <Account, Long>{
    Optional<Account> findByEmail(String email); 
}
