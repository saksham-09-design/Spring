package org.example.formvalidation.model;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class LoginClass {

    @Size(min=3,max=20)
    @NotEmpty(message = "Name should not be empty")
    private String name;

    @Min(value=18,message = "Age must be greater than 18")
    @NotNull(message = "Age should not be empty")
    private Integer age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}

