package com.skillsync.controller;

import com.skillsync.dto.MatchDTO;
import com.skillsync.entity.MatchStatus;
import com.skillsync.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @PostMapping("/find/{userId}")
    public ResponseEntity<List<MatchDTO>> findMatches(@PathVariable Long userId) {
        return ResponseEntity.ok(matchService.findAndCreateMatchesForUser(userId));
    }

    @GetMapping
    public ResponseEntity<List<MatchDTO>> getAll(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return ResponseEntity.ok(matchService.getMatchesByUserId(userId));
        }
        return ResponseEntity.ok(matchService.getAllMatches());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(matchService.getMatchById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MatchDTO> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        MatchStatus status = MatchStatus.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(matchService.updateMatchStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        matchService.deleteMatch(id);
        return ResponseEntity.noContent().build();
    }
}
