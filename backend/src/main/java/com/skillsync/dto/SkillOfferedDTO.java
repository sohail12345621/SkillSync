package com.skillsync.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkillOfferedDTO {

    private Long id;

    @NotNull(message = "User id is required")
    private Long userId;

    @NotBlank(message = "Skill name is required")
    private String skillName;

    @NotBlank(message = "Proficiency level is required")
    private String proficiencyLevel;

    private String description;
}
