package com.fitmatch.api;

import com.fitmatch.common.ApiResponse;
import com.fitmatch.domain.match.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/matches")
@RequiredArgsConstructor
public class MatchApi {
    private final MatchService matchService;

    @PostMapping
    public ApiResponse<Long> request(@RequestParam Long userId, @RequestParam Long trainerId){
        return ApiResponse.ok(matchService.requestMatch(userId, trainerId));
    }

    @PatchMapping("/{id}/approve")
    public ApiResponse<Void> approve(@PathVariable Long id, @RequestParam Long trainerId){
        matchService.approve(id, trainerId);
        return ApiResponse.ok(null);
    }

    @PatchMapping("/{id}/reject")
    public ApiResponse<Void> reject(@PathVariable Long id, @RequestParam Long trainerId){
        matchService.reject(id, trainerId);
        return ApiResponse.ok(null);
    }

    @PatchMapping("/{id}/end")
    public ApiResponse<Void> end(@PathVariable Long id, @RequestParam Long actorId, @RequestParam String reason){
        matchService.end(id, actorId, reason);
        return ApiResponse.ok(null);
    }
}
