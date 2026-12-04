package com.example.himehinaapi.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Calender {
    private long calender_id;
    private LocalDate calender_dates;  //予定の日付
    private String calender_title;
    private String calender_content;
    private LocalDateTime createdAt;
}
