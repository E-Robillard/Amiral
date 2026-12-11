package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.auth.results.AuthResult;

import java.time.LocalDate;

public interface AuthService {

    AuthResult login(String login, String password);
    AuthResult register(String email, String password, String firstname, LocalDate birth);

}
