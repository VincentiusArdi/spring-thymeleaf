package com.thymeleaf.demo.service;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import com.thymeleaf.demo.model.Student;

@Service
public interface StuntingService {

    List<Student> getAllStudents(
        @Param("kelas") Integer kelas, 
        @Param("jenisKelamin") String jenisKelamin
    ) throws Exception;
}
