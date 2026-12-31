package com.smartclinic.patient.exception;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException() {
        super("Patient profile not found");
    }
}