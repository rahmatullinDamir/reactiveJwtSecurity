package rahmatullin.dev.reactiveSecurity.services;

import rahmatullin.dev.reactiveSecurity.models.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {
    Mono<User> findByUsername(String username);
    Mono<User> saveUser(User user);
    Flux<User> getAllUsers();

}
