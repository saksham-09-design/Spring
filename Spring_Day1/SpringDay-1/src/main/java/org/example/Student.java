package org.example;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
    List<String> stuNames;
    Set<Integer> stuId;
    Map<String,Integer> stuMarks;

    public Map<String, Integer> getStuMarks() {
        return stuMarks;
    }

    public void setStuMarks(Map<String, Integer> stuMarks) {
        this.stuMarks = stuMarks;
    }

    public List<String> getStuNames() {
        return stuNames;
    }

    public void setStuNames(List<String> stuNames) {
        this.stuNames = stuNames;
    }

    public Set<Integer> getStuId() {
        return stuId;
    }

    public void setStuId(Set<Integer> stuId) {
        this.stuId = stuId;
    }
}
