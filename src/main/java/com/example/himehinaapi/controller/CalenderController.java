package com.example.himehinaapi.controller;


import com.example.himehinaapi.dto.Calender;
import com.example.himehinaapi.service.CalenderService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/calenders")
public class CalenderController {
    private final CalenderService calenderService;

    public CalenderController(CalenderService calenderService) {
        this.calenderService = calenderService;
    }

    @GetMapping
    public ResponseEntity<List<Calender>> findAllCalenders() {
        List<Calender> calenders = calenderService.findAll();

//        return new ResponseEntity<>(calenders, HttpStatus.OK);
        return ResponseEntity.ok(calenders);
    }

    @PostMapping
    public ResponseEntity<Calender> saveCalender(@RequestBody Calender calender,
                                                 UriComponentsBuilder uriBuilder) {
        Calender createdCalender = calenderService.saveCalender(calender);

        URI location = uriBuilder.path("api/calenders/{calender_id}")
                .buildAndExpand(createdCalender.getCalender_id()).toUri();

//        HttpHeaders headers = new HttpHeaders();
//        headers.setLocation(location);
//
//        return new ResponseEntity<>(createdCalender, headers, HttpStatus.CREATED);

        return ResponseEntity.created(location).body(createdCalender);

    }

    @GetMapping("/{calender_id}")
    public ResponseEntity<Calender> findById(@PathVariable Long calender_id) {
        Calender calender = calenderService.findById(calender_id);

        return ResponseEntity.ok(calender);
    }

    @DeleteMapping("/{calender_id}")
    public ResponseEntity<Void> delete(@PathVariable long calender_id) {
        calenderService.delete(calender_id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{calender_id}")
    public ResponseEntity<Calender> update(@PathVariable long calender_id,
                                           @RequestBody Calender calender){
        calenderService.update(calender, calender_id);

        return ResponseEntity.ok(calender);
    }

}
