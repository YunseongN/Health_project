package com.fitmatch.domain.match;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Collection;

public interface MatchRepository extends JpaRepository<Match, Long> {
    boolean existsByUserIdAndStatusIn(Long userId, Collection<Match.Status> statuses);
}
