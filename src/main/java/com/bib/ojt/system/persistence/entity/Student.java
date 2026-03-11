package com.bib.ojt.system.persistence.entity;

import com.bib.ojt.system.web.form.StudentForm;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
//import java.util.Date;

@Setter
@Getter
@Entity
@Table(name = "student_list")
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentId;

    private String name;

    private String email;

    private Integer age;

    private int gender;

    private String address;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


    //Student <= StudentForm
    public Student(StudentForm studentForm) {
        this.studentId = studentForm.getStudentId();
        this.name = studentForm.getName();
        this.email = studentForm.getEmail();
        this.age = studentForm.getAge();
        this.gender = studentForm.getGender();
        this.address = studentForm.getAddress();
        this.updatedAt = studentForm.getUpdatedAt();
        this.createdAt = studentForm.getCreatedAt();
    }

}
