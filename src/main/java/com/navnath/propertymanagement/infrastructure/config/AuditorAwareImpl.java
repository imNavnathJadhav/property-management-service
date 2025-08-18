package com.navnath.propertymanagement.infrastructure.config;

import lombok.NonNull;
import org.springframework.data.domain.ReactiveAuditorAware;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class AuditorAwareImpl implements ReactiveAuditorAware<String> {

    @Override
    @NonNull
    public Mono<String> getCurrentAuditor() {
        return Mono.just("system");
    }
}

/*
return ReactiveSecurityContextHolder.getContext()
         .map(securityContext -> securityContext.getAuthentication())
        .filter(auth -> auth != null && auth.isAuthenticated())
        .map(auth -> auth.getName()) // username from Principal
        .defaultIfEmpty("SYSTEM");
 */
