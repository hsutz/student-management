package com.bib.ojt.system.bl.service.student.Impl;

import com.bib.ojt.system.bl.service.student.StudentService;
import com.bib.ojt.system.persistence.dao.student.StudentRepository;
import com.bib.ojt.system.persistence.entity.Student;
import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public void doAddStudent(StudentForm studentForm) {
        Student student = new Student(studentForm);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        studentRepository.save(student);
    }

    @Override
    public Page<Student> doGetStudentPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("studentId").ascending());
        return studentRepository.findAll(pageable);
    }

    @Override
    public void doUpdateStudent(StudentForm studentForm) {
        Optional<Student> optionalStudent = studentRepository.findById(studentForm.getStudentId());
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(studentForm.getName());
            student.setEmail(studentForm.getEmail());
            student.setAge(studentForm.getAge());
            student.setGender(studentForm.getGender());
            student.setAddress(studentForm.getAddress());
            studentRepository.save(student);
        } else {
            throw new RuntimeException("Student not found with ID: " + studentForm.getStudentId());
        }
    }

    @Override
    public void deleteStudentById(Integer studentId) {
        studentRepository.deleteById(studentId);
    }


}
