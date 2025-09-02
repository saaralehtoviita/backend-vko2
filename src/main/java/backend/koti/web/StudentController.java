package backend.koti.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import backend.koti.domain.Student;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {
    //luodaan lista opiskelijoista
    public static List<Student> studentList = new ArrayList<>();

    static {
        studentList.add(new Student("Aku", "Ankka"));
        studentList.add(new Student("Iines", "Ankka"));
        studentList.add(new Student("Hannu ", "Hanhi"));

    }

    @GetMapping("/students")
    public String showStudents(Model model) {
        model.addAttribute("students", studentList);
        return "students";
    }

}
