package com.smartclinic.schedule.exception;

public class InvalidScheduleTimeException extends RuntimeException {
    public InvalidScheduleTimeException() {
        super("End time must be after start time");
    }
}