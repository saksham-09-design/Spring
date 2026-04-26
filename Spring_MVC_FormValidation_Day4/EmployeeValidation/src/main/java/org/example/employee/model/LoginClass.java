package org.example.employee.model;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class LoginClass {

    @NotNull(message = "Name cannot be empty!")
    @Size(min=3, max=25)
    private String name;

    @NotNull(message = "Designation cannot be empty!")
    @Min(value = 1, message = "Designation Level Must be greater than 1")
    @Max(value = 13, message = "Designation Level Must be less than 14")
    private Integer desg;

    @NotNull(message = "Salary cannot be empty!")
    @Min(value = 10000, message = "Salary must be greater than 10000")
    private Double sal;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDesg() {
        return desg;
    }

    public void setDesg(Integer desg) {
        this.desg = desg;
    }

    public Double getSal() {
        return sal;
    }

    public void setSal(Double sal) {
        this.sal = sal;
    }
}
