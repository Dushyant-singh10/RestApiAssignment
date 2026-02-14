package com.example.RestApiAssigment.Model;

import jakarta.validation.constraints.Min;

public class Employee {
    private int id;
    @Min(value = 18,message = "not less than 18")
    private int age;
    private String name;

    public Employee(int id,int age,String name){
        this.id=id;
        this.age=age;
        this.name=name;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", age=" +age+ ",name=" + name +"]";

    }
}
