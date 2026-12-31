package com.smartclinic.schedule.service;

import com.smartclinic.schedule.dto.request.CreateScheduleRequest;
import com.smartclinic.schedule.dto.response.ScheduleResponse;

import java.util.List;

public interface ScheduleService {

    ScheduleResponse createSchedule(Long doctorId, CreateScheduleRequest request);
    List<ScheduleResponse> getSchedulesByDoctor(Long doctorId);
}