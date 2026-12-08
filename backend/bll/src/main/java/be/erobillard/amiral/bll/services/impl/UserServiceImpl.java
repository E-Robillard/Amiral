package be.erobillard.amiral.bll.services.impl;

import be.erobillard.amiral.bll.models.auth.results.TokenContext;
import be.erobillard.amiral.bll.services.UserService;
import be.erobillard.amiral.bll.models.auth.results.AuthResult;
import be.erobillard.amiral.bll.utils.JwtUtils;
import be.erobillard.amiral.dal.repositories.UserRepository;
import be.erobillard.amiral.dl.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service @RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;

    @Override
    public AuthResult register(String email, String password, String firstname, LocalDate birth) {
        User request = new User(email, passwordEncoder.encode(password), firstname, birth);
        User inserted = userRepository.save(request);

        String token = jwtUtils.generateAccessToken(inserted);
        return AuthResult.fromUserAndToken(inserted, token);
    }

    @Override
    public AuthResult login(String login, String password) {
        User existing = userRepository.getUserByEmail(login).orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, existing.getPassword())) throw new RuntimeException("User not found");

        String token = jwtUtils.generateAccessToken(existing);
        return AuthResult.fromUserAndToken(existing, token);
    }

    @Override
    public User getUserFromContext(TokenContext context) {
        User existing = userRepository.findById(context.userId()).orElseThrow(() -> new RuntimeException("User not found"));
        if (existing.getTokenVersion() != context.versionId()) throw new RuntimeException("Outdated token");

        return existing;
    }
}
