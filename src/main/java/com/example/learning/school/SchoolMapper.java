package com.example.learning.school;


import org.springframework.stereotype.Component;

@Component
public class SchoolMapper{

    public School toSchool(SchoolDto dto){
        return new School(dto.name());
    }

    public SchoolDto schoolDto(School school){
        return new SchoolDto(school.getName());
    }


}
