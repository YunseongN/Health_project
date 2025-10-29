package com.fitmatch.domain.match;

public interface MatchService {
    Long requestMatch(Long userId, Long trainerId);
    void approve(Long matchId, Long trainerId);
    void reject(Long matchId, Long trainerId);
    void end(Long matchId, Long actorId, String reason);
}
