package com.skillsync.dto;

import com.skillsync.entity.SessionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionDTO {

    private Long id;

    @NotNull(message = "Match id is required")
    private Long matchId;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Time is required")
    private LocalTime time;

    @NotNull(message = "Mode is required")
    private String mode;

    private String meetingLink;

    private SessionStatus status;

    private Integer rating;
}
