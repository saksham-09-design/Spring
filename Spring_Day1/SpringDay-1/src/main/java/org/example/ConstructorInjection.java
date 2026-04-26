package org.example;

public class ConstructorInjection {
    private final String val;
    private final int num;

    public ConstructorInjection(String val, int num) {
        this.val = val;
        this.num = num;
    }

    public String getVal() {
        return val;
    }

    public int getNum() {
        return num;
    }
}
