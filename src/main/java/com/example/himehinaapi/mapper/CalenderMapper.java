package com.example.himehinaapi.mapper;


import com.example.himehinaapi.dto.Calender;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CalenderMapper {

    @Select("""
        SELECT calenders.calender_id, calender_dates, calender_title, calender_content, created_at
        FROM calenders
        ORDER BY created_at DESC
        """)
    List<Calender> findAll();

    @Insert("""
        INSERT INTO calenders (calender_dates, calender_title, calender_content)
        VALUES (#{calender_dates}, #{calender_title}, #{calender_content})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id,createdAt", keyColumn = "id,created_at")
    int insert(Calender calender);

    @Select("""
        SELECT calender_id, calender_dates, calender_title, calender_content, created_at
        FROM calenders
        WHERE calender_id = #{calender_id}
        """)
    Calender findById(long id);

    @Delete("DELETE FROM calenders WHERE calender_id = #{calender_id}")
    int delete(long calender_id);

    @Update("""
    UPDATE calenders
    SET calender_dates = #{dates},
        calender_title = #{title},
        calender_content = #{content},
    WHERE calender_id = #{id}
    """)
    int update(Calender calender);
}