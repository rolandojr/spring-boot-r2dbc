package org.example.springbootr2dbc.schedulers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springbootr2dbc.repositories.UserTetisRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserTetisTtlJob {

    private final UserTetisRepository repository;


    @Scheduled(fixedDelay = 60_000) // cada 1 min
    public void releaseExpiredLocks() {
        repository.releaseExpired()
                .doOnNext(id ->
                        log.info("Released expired user_tetis id={}", id)
                )
                .doOnError(e ->
                        log.error("TTL job failed", e)
                )
                .subscribe();
    }
}
