package com.dedahack.portfolio.email.api;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*") // later restrict to your portfolio domain
public class ContactApiController {

    private static final Logger log = LoggerFactory.getLogger(ContactApiController.class);

    @PostMapping
    public ResponseEntity<?> handleContact(@Valid @RequestBody ContactRequest request) {
        // For now, just log and pretend to handle it.
        log.info("New contact message from {} <{}>: {}",
                request.getName(), request.getEmail(), request.getMessage());

        // TODO: later add email sending or DB save

        return ResponseEntity.ok().body("{\"status\":\"ok\"}");
    }
}