package com.thymeleaf.demo.service.impl;

import com.thymeleaf.demo.service.StuntingService;
import com.thymeleaf.demo.model.Student;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.logging.log4j.Logger;
import org.apache.ibatis.annotations.Param;
import org.apache.logging.log4j.LogManager;

import com.thymeleaf.demo.dao.StuntingDao;

@Service
public class StuntingServiceImpl implements StuntingService{

    private static Logger logger = LogManager.getLogger(StuntingServiceImpl.class);

    @Autowired
    private StuntingDao dao;

    @Override
    public List<Student> getAllStudents(
        @Param("kelas") Integer kelas, 
        @Param("jenisKelamin") String jenisKelamin
    ) throws Exception {
        logger.info("Getting data murid");

        List<Student> resp = new ArrayList<>();

        try{

            logger.info("Getting data from database, with param Kelas {}, JenisKelamin {}", 
                        kelas, jenisKelamin);

            resp = dao.findStudent(kelas, jenisKelamin);

            return resp;

        }catch(Exception e){
            logger.error(e.getMessage());

            throw e;
        }


    }
    
}
