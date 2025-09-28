package rahmatullin.dev.reactiveSecurity.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import rahmatullin.dev.reactiveSecurity.utils.JwtUtil;
import rahmatullin.dev.reactiveSecurity.dto.AuthRequest;
import rahmatullin.dev.reactiveSecurity.dto.JwtResponse;
import rahmatullin.dev.reactiveSecurity.dto.RegistrationRequst;
import rahmatullin.dev.reactiveSecurity.models.User;
import rahmatullin.dev.reactiveSecurity.models.enums.UserRoles;
import rahmatullin.dev.reactiveSecurity.services.UserService;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;


    @GetMapping("/login")
    public String getLoginPage() {
        return "login_page";
    }

    @GetMapping("/registration")
    public String getRegisterPage() {
        return "register_page";
    }

    @PostMapping("/registration")
    @ResponseBody
    public Mono<ResponseEntity<User>> register(@Valid @RequestBody RegistrationRequst registrationRequst) {

        User savedUser = User.builder()
                        .role(UserRoles.ROLE_USER)
                        .username(registrationRequst.username())
                        .password(passwordEncoder.encode(registrationRequst.password()))
                        .build();

        return userService.saveUser(savedUser)
                .map(user -> ResponseEntity.status(HttpStatus.CREATED).body(user))
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    @PostMapping("/login")
    @ResponseBody
    public Mono<ResponseEntity<JwtResponse>> login(@RequestBody AuthRequest authRequest) {
      return userService.findByUsername(authRequest.username())
              .filter(user -> passwordEncoder.matches(authRequest.password(), user.getPassword()))
              .map(user -> ResponseEntity.ok(new JwtResponse(jwtUtil.generateToken(user))))
              .defaultIfEmpty(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }


}
