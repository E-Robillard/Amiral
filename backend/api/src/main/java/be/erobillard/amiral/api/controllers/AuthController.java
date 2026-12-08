package be.erobillard.amiral.api.controllers;

import be.erobillard.amiral.api.models.auth.requests.LoginRequest;
import be.erobillard.amiral.api.models.auth.requests.RegisterRequest;
import be.erobillard.amiral.api.models.auth.responses.LoginResponse;
import be.erobillard.amiral.bll.models.auth.results.AuthResult;
import be.erobillard.amiral.bll.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController @AllArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("register")
    public ResponseEntity<LoginResponse> register(
            @Valid @RequestBody RegisterRequest req,
            BindingResult errors
    ) {
        AuthResult auth = userService.register(req.email(), req.password(), req.firstname(), req.birth());

        return ResponseEntity.ok(LoginResponse.fromAuthResult(auth));
    }

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest req,
            BindingResult errors
    ) {
        AuthResult auth = userService.login(req.email(), req.password());

        return ResponseEntity.ok(LoginResponse.fromAuthResult(auth));
    }

}
