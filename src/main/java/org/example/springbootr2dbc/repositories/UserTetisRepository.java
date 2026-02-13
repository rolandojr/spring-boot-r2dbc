package org.example.springbootr2dbc.repositories;


import org.example.springbootr2dbc.models.UserTetis;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface UserTetisRepository extends ReactiveCrudRepository<UserTetis, Integer> {

    @Query("""
                UPDATE user_tetis
                SET available = false,
                    locked_at = NOW()
                WHERE id = (
                    SELECT id
                    FROM user_tetis
                    WHERE available = true
                    ORDER BY id
                    FOR UPDATE SKIP LOCKED
                    LIMIT 1
                )
                RETURNING *
            """)
    Mono<UserTetis> lockFirstAvailable();

    @Query("""
                UPDATE user_tetis
                SET available = true,
                    locked_at = NULL
                WHERE id = :id
                RETURNING *
            """)
    Mono<UserTetis> releaseById(Integer id);


    @Query("""
                UPDATE user_tetis
                SET available = true,
                    locked_at = NULL
                WHERE available = false
                  AND locked_at < NOW() - INTERVAL '1 minutes'
                RETURNING id
            """)
    Flux<Integer> releaseExpired();

}
