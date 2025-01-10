package edu.bbte.softneg.dhim2228.controller;

import edu.bbte.softneg.dhim2228.model.SchoolClass;
import edu.bbte.softneg.dhim2228.service.AggregatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AggregatorController {
    private final AggregatorService aggregatorService;

    @GetMapping("/api/aggregated-data")
    public List<SchoolClass> getAggregatedData() {
        return aggregatorService.getAggregatedData();
    }


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()); // ez a sot hosszabb, mint 120 sor, igy nem fit le a gradle check, igy a job sem
    }
}
