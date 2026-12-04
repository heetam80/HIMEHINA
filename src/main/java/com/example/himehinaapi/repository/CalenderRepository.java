package com.example.himehinaapi.repository;


import com.example.himehinaapi.dto.Calender;
import com.example.himehinaapi.exception.CalenderNotFoundException;
import com.example.himehinaapi.mapper.CalenderMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class  CalenderRepository {
    private final CalenderMapper calenderMapper;

    public CalenderRepository(CalenderMapper calenderMapper) {
        this.calenderMapper = calenderMapper;
    }

    public List<Calender> findAll(){
        return calenderMapper.findAll();
    }

    public int insertCarender(Calender calender) {
        return calenderMapper.insert(calender);
    }

    public Calender findById(long calender_id){
        return calenderMapper.findById(calender_id);
    }

    public boolean delete(long calender_id) {
        return calenderMapper.delete(calender_id) == 1;
    }

    public Calender update(Calender calender) {
        if(calenderMapper.update(calender) == 0){
            throw new CalenderNotFoundException(calender.getCalender_id());
        }
        return calender;
    }

}