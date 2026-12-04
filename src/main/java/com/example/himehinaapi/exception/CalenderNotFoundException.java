package com.example.himehinaapi.exception;

public class CalenderNotFoundException extends RuntimeException {

    public CalenderNotFoundException(long calender_id) {
        super("指定されたIDのノートが見つかりません：" + calender_id);
    }
}
