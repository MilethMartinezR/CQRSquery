package edu.uptc.swii.cqrsquery.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.uptc.swii.cqrsquery.model.Login;
import edu.uptc.swii.cqrsquery.repository.LoginRepository;

@RestController
public class LoginQueryController {

    private final LoginRepository loginRepository;

    public LoginQueryController(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    @GetMapping("/alllogins")
    public List<Login> getAllLogins() {
        return loginRepository.findAll();
    }

    @GetMapping("/findloginbyid")
    public Login getLoginById(@RequestParam String document) {
        return loginRepository.findById(document).get();
    }
}