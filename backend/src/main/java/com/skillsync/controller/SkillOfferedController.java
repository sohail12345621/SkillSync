package com.skillsync.controller;

import com.skillsync.dto.SkillOfferedDTO;
import com.skillsync.service.SkillOfferedService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills-offered")
@RequiredArgsConstructor
public class SkillOfferedController {

    private final SkillOfferedService skillOfferedService;

    @GetMapping
    public ResponseEntity<List<SkillOfferedDTO>> getAll(
            @RequestParam(required = false) Long userId) {
        if (userId != null) {
            return ResponseEntity.ok(skillOfferedService.getSkillsByUserId(userId));
        }
        return ResponseEntity.ok(skillOfferedService.getAllSkillsOffered());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SkillOfferedDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(skillOfferedService.getSkillById(id));
    }

    @PostMapping
    public ResponseEntity<SkillOfferedDTO> create(@Valid @RequestBody SkillOfferedDTO dto) {
        SkillOfferedDTO created = skillOfferedService.createSkill(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SkillOfferedDTO> update(@PathVariable Long id, @Valid @RequestBody SkillOfferedDTO dto) {
        return ResponseEntity.ok(skillOfferedService.updateSkill(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        skillOfferedService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }
}
