package edu.uptc.swii.cqrsquery.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import edu.uptc.swii.cqrsquery.model.Login;
import edu.uptc.swii.cqrsquery.repository.LoginRepository;

@Service
public class LoginService {

    private final LoginRepository loginRepository;

    public LoginService(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public void addLogin(Login login) {
        loginRepository.insert(login);
    }

    public void updateLogin(Login login) {
        loginRepository.save(login);
    }

    public void deleteLogin(Login login) {
        loginRepository.delete(login);
    }

    public List<Login> getAllLogins() {
        return loginRepository.findAll();
    }

    public Login getLoginById(String document) {
        Optional<Login> optLogin = loginRepository.findById(document);
        return optLogin.get();
    }
}