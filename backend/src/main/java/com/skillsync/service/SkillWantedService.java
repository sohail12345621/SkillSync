package com.skillsync.service;

import com.skillsync.dto.SkillWantedDTO;
import com.skillsync.entity.SkillWanted;
import com.skillsync.entity.User;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.SkillWantedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillWantedService {

    private final SkillWantedRepository skillWantedRepository;
    private final UserService userService;

    public List<SkillWantedDTO> getAllSkillsWanted() {
        return skillWantedRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<SkillWantedDTO> getSkillsByUserId(Long userId) {
        return skillWantedRepository.findByUserId(userId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SkillWantedDTO getSkillById(Long id) {
        return toDTO(findOrThrow(id));
    }

    public SkillWantedDTO createSkill(SkillWantedDTO dto) {
        User user = userService.findUserOrThrow(dto.getUserId());

        SkillWanted skill = new SkillWanted();
        skill.setSkillName(dto.getSkillName());
        skill.setDesiredLevel(dto.getDesiredLevel());
        skill.setUser(user);

        return toDTO(skillWantedRepository.save(skill));
    }

    public SkillWantedDTO updateSkill(Long id, SkillWantedDTO dto) {
        SkillWanted skill = findOrThrow(id);
        skill.setSkillName(dto.getSkillName());
        skill.setDesiredLevel(dto.getDesiredLevel());
        return toDTO(skillWantedRepository.save(skill));
    }

    public void deleteSkill(Long id) {
        SkillWanted skill = findOrThrow(id);
        skillWantedRepository.delete(skill);
    }

    private SkillWanted findOrThrow(Long id) {
        return skillWantedRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Wanted skill not found with id: " + id));
    }

    private SkillWantedDTO toDTO(SkillWanted skill) {
        return new SkillWantedDTO(
                skill.getId(),
                skill.getUser().getId(),
                skill.getSkillName(),
                skill.getDesiredLevel()
        );
    }
}
