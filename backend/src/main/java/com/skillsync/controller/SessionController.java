package com.skillsync.controller;

import com.skillsync.dto.RatingDTO;
import com.skillsync.dto.SessionDTO;
import com.skillsync.service.SessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @GetMapping
    public ResponseEntity<List<SessionDTO>> getAll(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long matchId) {
        if (userId != null) {
            return ResponseEntity.ok(sessionService.getSessionsByUserId(userId));
        }
        if (matchId != null) {
            return ResponseEntity.ok(sessionService.getSessionsByMatchId(matchId));
        }
        return ResponseEntity.ok(sessionService.getAllSessions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SessionDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.getSessionById(id));
    }

    @PostMapping
    public ResponseEntity<SessionDTO> schedule(@Valid @RequestBody SessionDTO dto) {
        SessionDTO created = sessionService.scheduleSession(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SessionDTO> update(@PathVariable Long id, @Valid @RequestBody SessionDTO dto) {
        return ResponseEntity.ok(sessionService.updateSession(id, dto));
    }

    @PatchMapping("/{id}/rate")
    public ResponseEntity<SessionDTO> rate(@PathVariable Long id, @Valid @RequestBody RatingDTO ratingDTO) {
        return ResponseEntity.ok(sessionService.rateSession(id, ratingDTO.getRating()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sessionService.deleteSession(id);
        return ResponseEntity.noContent().build();
    }
}
