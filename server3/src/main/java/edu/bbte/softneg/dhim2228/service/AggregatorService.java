package edu.bbte.softneg.dhim2228.service;

import edu.bbte.softneg.dhim2228.model.SchoolClass;
import edu.bbte.softneg.dhim2228.model.Teacher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    public List<SchoolClass> getAggregatedData() {
        List<Teacher> teachers = fetchTeachers();
        List<Map<String, Object>> classes = fetchClasses();

        Map<Integer, Teacher> teacherMap = teachers.stream()
                .collect(Collectors.toMap(Teacher::getId, teacher -> teacher));

        List<SchoolClass> integratedClasses = new ArrayList<>();
        for (Map<String, Object> classData : classes) {
            SchoolClass classObject = new SchoolClass();
            classObject.setId((int) classData.get("id"));
            classObject.setName((String) classData.get("name"));
            classObject.setSchedule((String) classData.get("schedule"));

            int teacherId = (int) classData.get("teacher_id");
            classObject.setTeacher(teacherMap.get(teacherId));

            integratedClasses.add(classObject);
        }
        return integratedClasses;
    }

    private List<Teacher> fetchTeachers() {
        try {
            ResponseEntity<List<Teacher>> response = restTemplate.exchange(
                    server1Url + "/teacher",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<>() {
                    }
            );
            return response.getBody();
        } catch (RestClientException e) {
            throw new RuntimeException("Failed to fetch teachers: " + e.getMessage(), e);
        }
    }

    private List<Map<String, Object>> fetchClasses() {
        try {
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                    server2Url + "/class",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<>() {
                    }
            );
            return response.getBody();
        } catch (RestClientException e) {
            throw new RuntimeException("Failed to fetch classes: " + e.getMessage(), e);
        }
    }
}
