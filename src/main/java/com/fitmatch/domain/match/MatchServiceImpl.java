package com.fitmatch.domain.match;

import org.springframework.stereotype.Service;

@Service
public class MatchServiceImpl implements MatchService {
    @Override
    public Long requestMatch(Long userId, Long trainerId) {
        throw new UnsupportedOperationException("Implement requestMatch");
    }
    @Override
    public void approve(Long matchId, Long trainerId) {
        throw new UnsupportedOperationException("Implement approve");
    }
    @Override
    public void reject(Long matchId, Long trainerId) {
        throw new UnsupportedOperationException("Implement reject");
    }
    @Override
    public void end(Long matchId, Long actorId, String reason) {
        throw new UnsupportedOperationException("Implement end");
    }
}
