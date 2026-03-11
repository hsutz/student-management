package com.bib.ojt.system.web.controller.student;

import com.bib.ojt.system.bl.service.student.StudentService;
import com.bib.ojt.system.persistence.dao.student.StudentRepository;
import com.bib.ojt.system.persistence.entity.Student;
import com.bib.ojt.system.web.form.StudentForm;
//import jakarta.validation.Path;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.List;


@Controller
//@RestController
public class StudentController {

    //DI
    @Autowired
    StudentService studentService;

    @Autowired
    StudentRepository studentRepository;

    @GetMapping("/add")
    public ModelAndView getStudentRegistrationForm() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("student/addStudent"); //TODO 1
        modelAndView.addObject("studentForm", new StudentForm());//Form backing object 2
        return modelAndView;
    }

    @PostMapping(value = "/submit")
    public ModelAndView addStudent(@Valid @ModelAttribute("studentForm") StudentForm studentForm, BindingResult result) throws IOException {
        if (result.hasErrors()) {
            return new ModelAndView("student/addStudent");
        }
        MultipartFile image = studentForm.getImage();
        String imageName = image.getOriginalFilename();

        if (!image.isEmpty()) {
            Path imagePath = Paths.get(System.getProperty("user.dir"), "ojt", "uploads", imageName);
            Files.createDirectories(imagePath.getParent());
            Files.write(imagePath, image.getBytes());
        }

        studentForm.setImageName(imageName); // Save filename to DB
        studentService.doAddStudent(studentForm);
        System.out.println("Form submitted...");
        return new ModelAndView("redirect:/students");
    }

    @GetMapping({"/students", "/admin/dashboard"})
    public ModelAndView getStudentList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        ModelAndView modelAndView = new ModelAndView("student/studentList");

        Page<Student> studentPage = studentService.doGetStudentPage(page, size);
        List<StudentForm> studentList = studentPage.getContent().stream()
                .map(StudentForm::new)
                .toList();
        modelAndView.addObject("studentList", studentList);
        modelAndView.addObject("currentPage", page);
        modelAndView.addObject("pageSize", size);
        modelAndView.addObject("totalPages", studentPage.getTotalPages());
        modelAndView.addObject("hasNext", studentPage.hasNext());
        modelAndView.addObject("hasPrevious", studentPage.hasPrevious());


        return modelAndView;
    }

    @GetMapping("/students/update/{id}")
    public ModelAndView showUpdateForm(@PathVariable Integer id, @RequestParam int page) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        ModelAndView modelAndView = new ModelAndView("student/updateStudent");
        modelAndView.addObject("studentForm", new StudentForm(student));
        modelAndView.addObject("page", page);
        return modelAndView;
    }

    @PostMapping("/students/update")
    public String updateStudent(@ModelAttribute StudentForm studentForm, @RequestParam int page) {
        studentService.doUpdateStudent(studentForm);
        return "redirect:/students?page=" + page;
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Integer id, RedirectAttributes redirectAttributes, @RequestParam int page) {
        studentService.deleteStudentById(id);
        redirectAttributes.addFlashAttribute("message", "Student deleted successfully.");
        return "redirect:/students?page=" + page;
    }

}
