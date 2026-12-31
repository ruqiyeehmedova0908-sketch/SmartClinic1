package com.smartclinic.schedule.service;

import com.smartclinic.doctor.entity.Doctor;
import com.smartclinic.doctor.exception.DoctorNotFoundException;
import com.smartclinic.doctor.repository.DoctorRepository;
import com.smartclinic.schedule.dto.request.CreateScheduleRequest;
import com.smartclinic.schedule.dto.response.ScheduleResponse;
import com.smartclinic.schedule.entity.Schedule;
import com.smartclinic.schedule.exception.InvalidScheduleTimeException;
import com.smartclinic.schedule.exception.ScheduleAlreadyExistsException;
import com.smartclinic.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public ScheduleResponse createSchedule(Long doctorId, CreateScheduleRequest request) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new DoctorNotFoundException(doctorId));

        if (!request.endTime().isAfter(request.startTime())) {
            throw new InvalidScheduleTimeException();
        }

        if (scheduleRepository.existsByDoctorIdAndDayOfWeek(doctorId, request.dayOfWeek())) {
            throw new ScheduleAlreadyExistsException(request.dayOfWeek());
        }

        Schedule saved = scheduleRepository.save(
                new Schedule(doctor, request.dayOfWeek(), request.startTime(), request.endTime())
        );

        return new ScheduleResponse(
                saved.getId(),
                doctor.getId(),
                saved.getDayOfWeek(),
                saved.getStartTime(),
                saved.getEndTime()
        );
    }
    @Override
    @Transactional(readOnly = true)
    public List<ScheduleResponse> getSchedulesByDoctor(Long doctorId) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new DoctorNotFoundException(doctorId);
        }

        return scheduleRepository.findByDoctorId(doctorId).stream()
                .map(schedule -> new ScheduleResponse(
                        schedule.getId(),
                        doctorId,
                        schedule.getDayOfWeek(),
                        schedule.getStartTime(),
                        schedule.getEndTime()
                ))
                .toList();
    }
}