package com.fitmatch.api;

import com.fitmatch.api.dto.PlanWeekDto;
import com.fitmatch.common.ApiResponse;
import com.fitmatch.domain.plan.PlanDay;
import com.fitmatch.domain.plan.PlanItem;
import com.fitmatch.domain.plan.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PlanApi {
    private final PlanService planService;

    @PostMapping("/matches/{matchId}/plans/weeks")
    public ApiResponse<Long> createWeek(@PathVariable Long matchId,
                                        @RequestParam String weekStartDate,
                                        @RequestParam(required=false) String note){
        Long id = planService.createWeek(matchId, LocalDate.parse(weekStartDate), note);
        return ApiResponse.ok(id);
    }

    @GetMapping("/matches/{matchId}/plans/weeks")
    public ApiResponse<List<PlanWeekDto>> listWeeks(@PathVariable Long matchId,
                                                    @RequestParam(required=false) String month){
        return ApiResponse.ok(planService.getWeeks(matchId, month));
    }

    @PostMapping("/plans/weeks/{weekId}/days")
    public ApiResponse<Long> createDay(@PathVariable Long weekId, @RequestParam String date){
        return ApiResponse.ok(planService.createDay(weekId, LocalDate.parse(date)));
    }

    public record AddItemReq(String type, String title, String description, Integer kcal, String targetJson){}

    @PostMapping("/plans/days/{dayId}/items")
    public ApiResponse<Long> addItem(@PathVariable Long dayId, @RequestBody AddItemReq req){
        Long id = planService.addItem(dayId, PlanItem.Type.valueOf(req.type()), req.title(), req.description(), req.kcal(), req.targetJson());
        return ApiResponse.ok(id);
    }

    @PatchMapping("/plans/days/{dayId}/status")
    public ApiResponse<Void> setDayStatus(@PathVariable Long dayId, @RequestParam String status){
        planService.setDayStatus(dayId, PlanDay.Status.valueOf(status));
        return ApiResponse.ok(null);
    }

    @PostMapping("/plans/items/{itemId}/check")
    public ApiResponse<Void> check(@PathVariable Long itemId, @RequestParam Long userId, @RequestParam boolean checked){
        planService.checkItem(itemId, userId, checked);
        return ApiResponse.ok(null);
    }
}
