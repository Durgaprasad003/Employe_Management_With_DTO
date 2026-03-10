package com.example.spring.service.impl;

import com.example.spring.DTO.Addstudentrequestdto;
import com.example.spring.DTO.StudentDTO;
import com.example.spring.Repository.StudentRepository;
import com.example.spring.entity.student;
import com.example.spring.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class Studentserviceimpl    implements StudentService {

    private  final StudentRepository studentrepo;
    private final ModelMapper modelMapper;

    // 🔹 Get Student By I


    @Override
    public List<StudentDTO> getallstudents() {
        return studentrepo.findAll()
                .stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    @Override
    public StudentDTO getstudentbyid(long id) {
        student stud= studentrepo.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found with id " + id)
                );

        return modelMapper.map(stud, StudentDTO.class);
    }

    @Override
    public StudentDTO createnewstudent(Addstudentrequestdto addstudentrequestdto) {
        student student=studentrepo.save(modelMapper.map(addstudentrequestdto,student.class));
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public void deletestudentbyid(long id) {
        if(!studentrepo.existsById(id))
        {
             throw  new IllegalArgumentException("student doesnot exist by this id"+id);
        }
        studentrepo.deleteById(id);
    }

    @Override
    public StudentDTO updateStudent(Long id, Addstudentrequestdto dto) {

        student student = studentrepo.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found with id " + id));

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        student updatedStudent = studentrepo.save(student);

        return modelMapper.map(updatedStudent, StudentDTO.class);
    }

    @Override
    public StudentDTO  updatepartialStudent(long id, Map<String, Object> updates) {

        student student = studentrepo.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found with id " + id));

        updates.forEach((field, value) -> {

            switch (field) {

                case "name":
                    student.setName((String) value);
                    break;

                case "email":
                    student.setEmail((String) value);
                    break;

                default:
                    throw new IllegalArgumentException("Field not allowed: " + field);
            }
        });

        student updatedStudent = studentrepo.save(student);

        return modelMapper.map(updatedStudent, StudentDTO.class);
    }
    }



