package rahmatullin.dev.reactiveSecurity.security;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import rahmatullin.dev.reactiveSecurity.utils.JwtUtil;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthManager implements ReactiveAuthenticationManager {

    public final JwtUtil jwtUtil;

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        String authToken = authentication.getCredentials().toString();

        String username;

        try {
            username = jwtUtil.extractUsername(authToken);
        } catch (Exception e) {
            log.info("exception: " + e);
            username = null;
        }

        if (username != null && jwtUtil.isActive(authToken)) {

            Claims claims = jwtUtil.extractClaims(authToken);

            List<String> roles = claims.get("role", List.class);
            List<SimpleGrantedAuthority> authority =
                    roles.stream().map(SimpleGrantedAuthority::new)
                            .toList();


            UsernamePasswordAuthenticationToken authenticationToken
                    = new UsernamePasswordAuthenticationToken(
                    username,
                    null,
                    authority
            );

            return Mono.just(authenticationToken);
        }

        return Mono.empty();
    }
}
