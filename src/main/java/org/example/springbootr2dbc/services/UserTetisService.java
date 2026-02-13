package org.example.springbootr2dbc.services;

import lombok.RequiredArgsConstructor;
import org.example.springbootr2dbc.models.UserTetis;
import org.example.springbootr2dbc.repositories.UserTetisRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

@Service
@RequiredArgsConstructor
public class UserTetisService {

    private final UserTetisRepository repository;
    private final TransactionalOperator tx;


    public Flux<UserTetis> findAll() {
        return repository.findAll();
    }

    public Mono<UserTetis> takeFirstAvailable() {
        return tx.transactional(repository.lockFirstAvailable()
                        .switchIfEmpty(Mono.error(new RuntimeException("No available user_tetis")
                        )))
                .retryWhen(Retry.backoff(3, Duration.ofMillis(200))
                        .maxBackoff(Duration.ofSeconds(2))
                        .filter(ex -> ex instanceof IllegalStateException))
                .timeout(Duration.ofSeconds(2))
                .onErrorMap(TimeoutException.class,
                        e -> new RuntimeException("Resource timeout"));
    }

    public Mono<UserTetis> release(Integer id) {
        return tx.transactional(
                repository.releaseById(id)
                        .switchIfEmpty(Mono.error(
                                new IllegalStateException("UserTetis not found")
                        ))
        );
    }
}
