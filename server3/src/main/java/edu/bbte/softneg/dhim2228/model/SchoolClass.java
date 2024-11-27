package edu.bbte.softneg.dhim2228.model;

import lombok.Data;

@Data
public class SchoolClass {
    private int id;
    private String name;
    private Teacher teacher;
    private String schedule;
}

