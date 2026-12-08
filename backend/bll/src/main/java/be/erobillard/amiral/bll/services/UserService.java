package be.erobillard.amiral.bll.services;

import be.erobillard.amiral.bll.models.auth.results.AuthResult;
import be.erobillard.amiral.bll.models.auth.results.TokenContext;
import be.erobillard.amiral.dl.entities.User;

import java.time.LocalDate;

public interface UserService {
    AuthResult login(String login, String password);

    User getUserFromContext(TokenContext context);

    AuthResult register(String email, String password, String firstname, LocalDate birth);
}
