package rahmatullin.dev.reactiveSecurity.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rahmatullin.dev.reactiveSecurity.models.User;
import rahmatullin.dev.reactiveSecurity.repositories.UserRepository;
import rahmatullin.dev.reactiveSecurity.services.UserService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public Mono<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Flux<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Mono<User> saveUser(User user) {
        return userRepository.save(user);
    }
}
