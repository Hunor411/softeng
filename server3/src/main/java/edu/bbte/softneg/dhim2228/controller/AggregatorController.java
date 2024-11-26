package edu.bbte.softneg.dhim2228.controller;

import edu.bbte.softneg.dhim2228.service.AggregatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AggregatorController {
    private final AggregatorService aggregatorService;

    @GetMapping("/api/aggregated-data")
    public Map<String, Object> getAggregatedData() {
        return aggregatorService.getAggregatedData();
    }
}
