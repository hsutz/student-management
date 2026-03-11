package com.bib.ojt.system.web.form;

import com.bib.ojt.system.persistence.entity.Student;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class StudentForm {

    private Integer studentId;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    private Integer age;

    private int gender;

    @NotBlank(message = "Address is required")
    private String address;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private MultipartFile image;

    private String imageName;


    public StudentForm(Student student) {
        this.studentId = student.getStudentId();
        this.name = student.getName();
        this.email = student.getEmail();
        this.age = student.getAge();
        this.gender = student.getGender();
        this.address = student.getAddress();
        this.updatedAt = student.getUpdatedAt();
        this.createdAt = student.getCreatedAt();
//        this.image = student.getImage();
    }


}
