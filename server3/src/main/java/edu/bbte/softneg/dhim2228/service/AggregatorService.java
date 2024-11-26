package edu.bbte.softneg.dhim2228.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AggregatorService {

    private final RestTemplate restTemplate;

    @Value("${server1.url}")
    private String server1Url;

    @Value("${server2.url}")
    private String server2Url;

    public AggregatorService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> getAggregatedData() {
        Map<String, Object> teacher = restTemplate.getForObject(server1Url + "/teacher", Map.class);
        Map<String, Object> classInfo = restTemplate.getForObject(server2Url + "/class", Map.class);

        Map<String, Object> aggregatedData = new HashMap<>();
        aggregatedData.put("teacher", teacher);
        aggregatedData.put("class", classInfo);

        return aggregatedData;
    }
}