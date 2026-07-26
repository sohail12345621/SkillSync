package com.skillsync.repository;

import com.skillsync.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MatchRepository extends JpaRepository<Match, Long> {

    @Query("SELECT m FROM Match m WHERE m.requester.id = :userId OR m.partner.id = :userId")
    List<Match> findAllByUserId(@Param("userId") Long userId);

    @Query("SELECT m FROM Match m WHERE " +
           "(m.requester.id = :userAId AND m.partner.id = :userBId) OR " +
           "(m.requester.id = :userBId AND m.partner.id = :userAId)")
    List<Match> findExistingBetweenUsers(@Param("userAId") Long userAId, @Param("userBId") Long userBId);

    Optional<Match> findByOfferedSkillIdAndWantedSkillId(Long offeredSkillId, Long wantedSkillId);
}
