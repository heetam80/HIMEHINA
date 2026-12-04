package com.example.himehinaapi.service;


import com.example.himehinaapi.dto.Calender;
import com.example.himehinaapi.exception.CalenderArgumentNotValidException;
import com.example.himehinaapi.exception.CalenderNotFoundException;
import com.example.himehinaapi.repository.CalenderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CalenderService {
    private final CalenderRepository calenderRepository;

    public CalenderService(CalenderRepository calenderRepository) {
        this.calenderRepository = calenderRepository;
    }

    public List<Calender> findAll() {
        return calenderRepository.findAll();
    }

    public Calender saveCalender(Calender calender) {

        if (calender.getCalender_title() == null || calender.getCalender_title().isEmpty()) {
            throw new CalenderArgumentNotValidException("title is empty");
        }

        if (calender.getCalender_content() == null || calender.getCalender_content().isEmpty()) {
            throw new CalenderArgumentNotValidException("content is empty");
        }

        calenderRepository.insertCarender(calender);
        return calender;
    }

    public Calender findById(long calender_id) {
        Calender calender = calenderRepository.findById(calender_id);

        if(calender == null){
            throw new CalenderNotFoundException(calender_id);
        }

        return calender;
    }

    public boolean delete(long calender_id) {
        if(!calenderRepository.delete(calender_id)) {
            throw new CalenderNotFoundException(calender_id);
        }
        return true;
    }

    @Transactional
    public Calender update(Calender calender, long calender_id){
        if (calender.getCalender_title() == null || calender.getCalender_title().isEmpty()) {
            throw new CalenderArgumentNotValidException("title is empty");
        }

        if (calender.getCalender_content() == null || calender.getCalender_content().isEmpty()) {
            throw new CalenderArgumentNotValidException("content is empty");
        }

        Calender targetCalender = calenderRepository.findById(calender_id);
        if(targetCalender == null){
            throw new CalenderNotFoundException(calender_id);
        }

        calender.setCalender_id(calender_id);
        calender.setCreatedAt(targetCalender.getCreatedAt());
        return calenderRepository.update(calender);
    }

}
