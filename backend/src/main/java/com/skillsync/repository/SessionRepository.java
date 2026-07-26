package com.skillsync.repository;

import com.skillsync.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {

    List<Session> findByMatchId(Long matchId);

    @Query("SELECT s FROM Session s WHERE s.match.requester.id = :userId OR s.match.partner.id = :userId")
    List<Session> findAllByUserId(@Param("userId") Long userId);
}
