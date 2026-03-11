package com.bib.ojt.system.bl.service.student;

import com.bib.ojt.system.persistence.entity.Student;
import com.bib.ojt.system.web.form.StudentForm;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface StudentService {

    void doAddStudent(StudentForm studentForm);

    Page<Student> doGetStudentPage(int page, int size);

    void doUpdateStudent(StudentForm studentForm);

    void deleteStudentById(Integer studentId);
}
