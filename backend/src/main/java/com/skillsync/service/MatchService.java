package com.skillsync.service;

import com.skillsync.dto.MatchDTO;
import com.skillsync.entity.*;
import com.skillsync.exception.ResourceNotFoundException;
import com.skillsync.repository.MatchRepository;
import com.skillsync.repository.SkillOfferedRepository;
import com.skillsync.repository.SkillWantedRepository;
import com.skillsync.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final UserRepository userRepository;
    private final SkillOfferedRepository skillOfferedRepository;
    private final SkillWantedRepository skillWantedRepository;

    /**
     * Scans all other users to find mutual matches for the given user and
     * persists any newly discovered matches.
     * Mutual match: user A offers a skill user B wants, AND user B offers a skill user A wants.
     */
    public List<MatchDTO> findAndCreateMatchesForUser(Long userId) {
        User userA = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        List<SkillOffered> aOffers = skillOfferedRepository.findByUserId(userId);
        List<SkillWanted> aWants = skillWantedRepository.findByUserId(userId);

        List<Match> newMatches = new ArrayList<>();

        List<User> otherUsers = userRepository.findAll().stream()
                .filter(u -> !u.getId().equals(userId))
                .collect(Collectors.toList());

        for (User userB : otherUsers) {
            List<SkillOffered> bOffers = skillOfferedRepository.findByUserId(userB.getId());
            List<SkillWanted> bWants = skillWantedRepository.findByUserId(userB.getId());

            for (SkillOffered aOffer : aOffers) {
                for (SkillWanted bWant : bWants) {
                    if (!aOffer.getSkillName().equalsIgnoreCase(bWant.getSkillName())) {
                        continue;
                    }
                    // A offers what B wants. Now check reverse: B offers what A wants.
                    for (SkillOffered bOffer : bOffers) {
                        for (SkillWanted aWant : aWants) {
                            if (bOffer.getSkillName().equalsIgnoreCase(aWant.getSkillName())) {
                                boolean exists = matchRepository
                                        .findByOfferedSkillIdAndWantedSkillId(aOffer.getId(), bWant.getId())
                                        .isPresent();
                                if (!exists) {
                                    Match match = new Match();
                                    match.setRequester(userA);
                                    match.setPartner(userB);
                                    match.setOfferedSkill(aOffer);
                                    match.setWantedSkill(bWant);
                                    match.setStatus(MatchStatus.PENDING);
                                    newMatches.add(matchRepository.save(match));
                                }
                            }
                        }
                    }
                }
            }
        }

        return newMatches.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<MatchDTO> getAllMatches() {
        return matchRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<MatchDTO> getMatchesByUserId(Long userId) {
        return matchRepository.findAllByUserId(userId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public MatchDTO getMatchById(Long id) {
        return toDTO(findOrThrow(id));
    }

    public MatchDTO updateMatchStatus(Long id, MatchStatus status) {
        Match match = findOrThrow(id);
        match.setStatus(status);
        return toDTO(matchRepository.save(match));
    }

    public void deleteMatch(Long id) {
        Match match = findOrThrow(id);
        matchRepository.delete(match);
    }

    public Match findMatchOrThrow(Long id) {
        return findOrThrow(id);
    }

    private Match findOrThrow(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found with id: " + id));
    }

    private MatchDTO toDTO(Match match) {
        return new MatchDTO(
                match.getId(),
                match.getRequester().getId(),
                match.getRequester().getName(),
                match.getPartner().getId(),
                match.getPartner().getName(),
                match.getOfferedSkill().getId(),
                match.getOfferedSkill().getSkillName(),
                match.getWantedSkill().getId(),
                match.getWantedSkill().getSkillName(),
                match.getStatus()
        );
    }
}
