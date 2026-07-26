package com.skillsync.service;

import com.skillsync.dto.SessionDTO;
import com.skillsync.entity.Match;
import com.skillsync.entity.Session;
import com.skillsync.entity.SessionStatus;
import com.skillsync.exception.BadRequestException;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final MatchService matchService;

    public List<SessionDTO> getAllSessions() {
        return sessionRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<SessionDTO> getSessionsByUserId(Long userId) {
        return sessionRepository.findAllByUserId(userId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<SessionDTO> getSessionsByMatchId(Long matchId) {
        return sessionRepository.findByMatchId(matchId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public SessionDTO getSessionById(Long id) {
        return toDTO(findOrThrow(id));
    }

    public SessionDTO scheduleSession(SessionDTO dto) {
        Match match = matchService.findMatchOrThrow(dto.getMatchId());

        Session session = new Session();
        session.setMatch(match);
        session.setDate(dto.getDate());
        session.setTime(dto.getTime());
        session.setMode(dto.getMode());
        session.setMeetingLink(dto.getMeetingLink());
        session.setStatus(SessionStatus.SCHEDULED);

        return toDTO(sessionRepository.save(session));
    }

    public SessionDTO updateSession(Long id, SessionDTO dto) {
        Session session = findOrThrow(id);
        session.setDate(dto.getDate());
        session.setTime(dto.getTime());
        session.setMode(dto.getMode());
        session.setMeetingLink(dto.getMeetingLink());
        if (dto.getStatus() != null) {
            session.setStatus(dto.getStatus());
        }
        return toDTO(sessionRepository.save(session));
    }

    public SessionDTO rateSession(Long id, Integer rating) {
        Session session = findOrThrow(id);

        if (session.getStatus() != SessionStatus.COMPLETED) {
            throw new BadRequestException("Only completed sessions can be rated");
        }

        session.setRating(rating);
        return toDTO(sessionRepository.save(session));
    }

    public void deleteSession(Long id) {
        Session session = findOrThrow(id);
        sessionRepository.delete(session);
    }

    private Session findOrThrow(Long id) {
        return sessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found with id: " + id));
    }

    private SessionDTO toDTO(Session session) {
        return new SessionDTO(
                session.getId(),
                session.getMatch().getId(),
                session.getDate(),
                session.getTime(),
                session.getMode(),
                session.getMeetingLink(),
                session.getStatus(),
                session.getRating()
        );
    }
}
