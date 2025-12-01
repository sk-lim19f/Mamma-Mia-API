package org.mammamia.store.command.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.service.RankingAggregationScheduler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/ranking")
public class RankingAggregationSchedulerController {

    private final RankingAggregationScheduler rankingAggregationScheduler;

    @PostMapping("/weekly")
    public void runWeekly() {
        rankingAggregationScheduler.aggregateWeeklyRanking();
    }

    @PostMapping("/monthly")
    public void runMonthly() {
        rankingAggregationScheduler.aggregateMonthlyRanking();
    }
}
