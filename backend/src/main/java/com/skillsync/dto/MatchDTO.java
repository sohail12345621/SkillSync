package com.skillsync.dto;

import com.skillsync.entity.MatchStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchDTO {

    private Long id;

    private Long requesterId;
    private String requesterName;

    private Long partnerId;
    private String partnerName;

    private Long offeredSkillId;
    private String offeredSkillName;

    private Long wantedSkillId;
    private String wantedSkillName;

    private MatchStatus status;
}
