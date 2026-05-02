package com.airtribe.meditrack.entity;

import java.io.Serializable;

public abstract class MedicalEntity implements Serializable {
    protected String id;

    public String getId() {
        return id;
    }
}