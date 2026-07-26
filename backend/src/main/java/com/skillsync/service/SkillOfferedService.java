package com.skillsync.service;

import com.skillsync.dto.SkillOfferedDTO;
import com.skillsync.entity.SkillOffered;
import com.skillsync.entity.User;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.SkillOfferedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillOfferedService {

    private final SkillOfferedRepository skillOfferedRepository;
    private final UserService userService;

    public List<SkillOfferedDTO> getAllSkillsOffered() {
        return skillOfferedRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<SkillOfferedDTO> getSkillsByUserId(Long userId) {
        return skillOfferedRepository.findByUserId(userId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SkillOfferedDTO getSkillById(Long id) {
        return toDTO(findOrThrow(id));
    }

    public SkillOfferedDTO createSkill(SkillOfferedDTO dto) {
        User user = userService.findUserOrThrow(dto.getUserId());

        SkillOffered skill = new SkillOffered();
        skill.setSkillName(dto.getSkillName());
        skill.setProficiencyLevel(dto.getProficiencyLevel());
        skill.setDescription(dto.getDescription());
        skill.setUser(user);

        return toDTO(skillOfferedRepository.save(skill));
    }

    public SkillOfferedDTO updateSkill(Long id, SkillOfferedDTO dto) {
        SkillOffered skill = findOrThrow(id);
        skill.setSkillName(dto.getSkillName());
        skill.setProficiencyLevel(dto.getProficiencyLevel());
        skill.setDescription(dto.getDescription());
        return toDTO(skillOfferedRepository.save(skill));
    }

    public void deleteSkill(Long id) {
        SkillOffered skill = findOrThrow(id);
        skillOfferedRepository.delete(skill);
    }

    private SkillOffered findOrThrow(Long id) {
        return skillOfferedRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Offered skill not found with id: " + id));
    }

    private SkillOfferedDTO toDTO(SkillOffered skill) {
        return new SkillOfferedDTO(
                skill.getId(),
                skill.getUser().getId(),
                skill.getSkillName(),
                skill.getProficiencyLevel(),
                skill.getDescription()
        );
    }
}
