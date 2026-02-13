package org.example.springbootr2dbc.controllers;

import lombok.RequiredArgsConstructor;
import org.example.springbootr2dbc.models.UserTetis;
import org.example.springbootr2dbc.services.UserTetisService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user-tetis")
@RequiredArgsConstructor
public class UserTetisController {

    private final UserTetisService service;

    @GetMapping
    public Flux<UserTetis> getAll() {
        return service.findAll();
    }

    @PostMapping("/available/take")
    public Mono<UserTetis> takeAvailable() {
        return service.takeFirstAvailable();
    }

    @PostMapping("/{id}/release")
    public Mono<UserTetis> release(@PathVariable Integer id) {
        return service.release(id);
    }
}
