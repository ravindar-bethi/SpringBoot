package com.student.action.controller;

import com.student.action.dao.StudentRepository;
import com.student.action.exception.StudentNotFoundException;
import com.student.action.model.Student;
import com.student.action.service.StudentService;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private StudentService studentService;

    @GetMapping("/external-students")
    public String viewExternalStudents(Model model){
       model.addAttribute("students",studentService.getExternalStudent());
       return "external-students";
    }

    @GetMapping("/external-webclient")
    public Mono<List> getExternalDataUsingWebClinet(Model model){
        Mono<List> monoList =  studentService.getEXTERNAL_STRING_URL_WebClient();
        System.out.println("monoList:"+monoList);
        return monoList;
    }

    @GetMapping
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        logger.info("Fetching student with id: {} " , id);
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student with ID:"+id +" not found"));
    }
    @PostMapping("/create")
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "Deleted student with id=" + id + " successfully.";
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student student_data = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student_data.setName(student.getName());
        student_data.setEmail(student.getEmail());
        student_data.setDepartment(student.getDepartment());
        return studentRepository.save(student_data);
    }

}
