package com.skillsync.controller;

import com.skillsync.dto.SkillWantedDTO;
import com.skillsync.service.SkillWantedService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills-wanted")
@RequiredArgsConstructor
public class SkillWantedController {

    private final SkillWantedService skillWantedService;

    @GetMapping
    public ResponseEntity<List<SkillWantedDTO>> getAll(
            @RequestParam(required = false) Long userId) {
        if (userId != null) {
            return ResponseEntity.ok(skillWantedService.getSkillsByUserId(userId));
        }
        return ResponseEntity.ok(skillWantedService.getAllSkillsWanted());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SkillWantedDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(skillWantedService.getSkillById(id));
    }

    @PostMapping
    public ResponseEntity<SkillWantedDTO> create(@Valid @RequestBody SkillWantedDTO dto) {
        SkillWantedDTO created = skillWantedService.createSkill(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SkillWantedDTO> update(@PathVariable Long id, @Valid @RequestBody SkillWantedDTO dto) {
        return ResponseEntity.ok(skillWantedService.updateSkill(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        skillWantedService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }
}
