package com.example.spring.Controller;

import com.example.spring.DTO.Addstudentrequestdto;
import com.example.spring.DTO.StudentDTO;
import com.example.spring.Repository.StudentRepository;
import com.example.spring.entity.student;
import com.example.spring.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private  final StudentService studentservice;
    @GetMapping("/student")
    public ResponseEntity<List<StudentDTO>> getStudent()
    {

        return ResponseEntity.status(HttpStatus.OK).body( studentservice.getallstudents());
    }

    @GetMapping("/student/{id}")
    public  ResponseEntity<StudentDTO> getstudentbyid(@PathVariable long id)
    {
//        return new StudentDTO(4l,"prasad","prasaddd@gmail.com");
            return ResponseEntity.status(HttpStatus.OK).body(studentservice.getstudentbyid(id));
    }
    @PostMapping("/student")
     public ResponseEntity<StudentDTO> createnewstudent(@RequestBody @Valid Addstudentrequestdto addstudentrequestdto)
    {
        System.out.println(addstudentrequestdto.toString());
     return  ResponseEntity.status(HttpStatus.CREATED).body(studentservice.createnewstudent(addstudentrequestdto));
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<Void> deletestudent(@PathVariable long id)
    {
        studentservice.deletestudentbyid(id);
        return  ResponseEntity.noContent().build();
    }

    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @RequestBody Addstudentrequestdto dto) {

        return ResponseEntity.ok(studentservice.updateStudent(id, dto));
    }

    @PatchMapping("/student/{id}")
    public ResponseEntity<StudentDTO> updatepartialStudent(
            @PathVariable Long id,
            @RequestBody Map<String,Object> updates ) {

        return ResponseEntity.ok(studentservice.updatepartialStudent(id, updates));
    }

    @GetMapping("/")
    public  String welcome()
    {
        return  "Welcome to our page ";
    }
}
