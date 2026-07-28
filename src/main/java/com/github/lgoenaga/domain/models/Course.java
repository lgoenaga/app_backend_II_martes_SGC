package com.github.lgoenaga.domain.models;

public class Course {
    Long id;
    String code;
    String name;
    String description;
    Integer maxCapacity;

    public Course(Long id, String code, String name, String description, Integer maxCapacity) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.maxCapacity = maxCapacity;
    }

    public Course() {}
}
