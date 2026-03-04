package com.example.mthree.service;

import com.example.mthree.entity.Student;
import com.example.mthree.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(long id){
        return studentRepository.findById(id).orElse(null);
    }

    public Student addStudent(Student student){
        return studentRepository.save(student);
    }

    public void deleteStudentById(Long id){
        studentRepository.deleteById(id);
    }

    public Student updateStudent(Long id, Student student){
        Student prod = studentRepository.findById(id).orElse(null);

        if(prod != null){
            prod.setName(student.getName());
            prod.setFees(student.getFees());
            prod.setSubjectName(student.getSubjectName());
            return studentRepository.save(prod);
        }
        return null;

    }
}
