package com.example.spring.service;

import com.example.spring.DTO.Addstudentrequestdto;
import com.example.spring.DTO.StudentDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDTO> getallstudents();

    StudentDTO getstudentbyid(long id);
    StudentDTO createnewstudent(Addstudentrequestdto addstudentrequestdto);
    void deletestudentbyid(long id);
    public StudentDTO updateStudent(Long id, Addstudentrequestdto dto);
    StudentDTO updatepartialStudent(long id, Map<String ,Object> updates);
}
