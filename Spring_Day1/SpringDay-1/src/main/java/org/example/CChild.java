package org.example;

import org.springframework.beans.factory.annotation.Autowired;

public class CChild {

    @Autowired
    private CClass cObj;

    public CClass getcObj() {
        return cObj;
    }

    public void setcObj(CClass cObj) {
        this.cObj = cObj;
    }
}
