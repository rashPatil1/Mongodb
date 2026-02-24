package org.example.mongodb.entity;

import org.springframework.data.mongodb.core.mapping.Field;

public class Department {

    @Field(name = "department_name")
    private String departmentName;

    @Field(name = "location")
    private String location;

    public String getDepartmentName() {
        return departmentName;
    }

    public String getLocation() {
        return location;
    }
}
