package com.thymeleaf.demo.dao;

import java.util.List;

import com.thymeleaf.demo.model.Student;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StuntingDao {

    @Select("""
        SELECT 
            dm.nama, 
            dm.tempat_lahir || ', ' || TO_CHAR(dm.tanggal_lahir::timestamp, 'DD-MM-YYYY') AS ttl, 
            dm.jenis_kelamin, 
            dm.agama, 
            dm.alamat
        FROM stunting_diagnosis.data_murid dm
        WHERE (#{kelas}::int IS NULL OR dm.kelas = #{kelas})
        AND (#{jenisKelamin}::varchar IS NULL OR dm.jenis_kelamin = #{jenisKelamin})
        ORDER BY dm.nama ASC
        """)
    List<Student> findStudent(
        @Param("kelas") Integer kelas, 
        @Param("jenisKelamin") String jenisKelamin
    ) throws Exception;

    @Select("""
        SELECT COUNT(*) FROM stunting_diagnosis.data_murid 
        WHERE (#{kelas}::integer IS NULL OR kelas = #{kelas})
        AND (#{jenisKelamin}::text IS NULL OR jenis_kelamin = #{jenisKelamin})
        """)
    int countStudent(@Param("kelas") Integer kelas, @Param("jenisKelamin") String jenisKelamin);
    
} 
