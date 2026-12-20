package com.springbootintuwaiqbootcamp.student.Controller;

import com.springbootintuwaiqbootcamp.student.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.student.Api.HonorsResponse;
import com.springbootintuwaiqbootcamp.student.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/students-manage")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();
    private int nextID = 1;

    @PostMapping("/add-student")
    public ApiResponse addStudent(@RequestBody Student student){
        student.setID(String.valueOf(nextID));
        students.add(student);
        nextID++;
        return new ApiResponse("Student was added successfully");
    }

    @GetMapping("/get-students")
    public ArrayList<Student> getStudents(){
        return students;
    }

    @PutMapping("/update-student/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student student){
        try {
            student.setID(students.get(index).getID());
            students.set(index, student);
            return new ApiResponse("Student was updated successfully");
        } catch (IndexOutOfBoundsException e) {
            return new ApiResponse(e.getMessage());
        }

    }

    @DeleteMapping("/delete-student/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
        try {
            students.remove(index);
            return new ApiResponse("Student was deleted successfully");
        }catch (IndexOutOfBoundsException e){
            return new ApiResponse(e.getMessage());
        }
    }

    @GetMapping("/get-students/honors")
    public HonorsResponse classifyStudentsHonors(){
        ArrayList<Student> firstHonorStudents = new ArrayList<>();
        ArrayList<Student> secondHonorStudents = new ArrayList<>();
        for (Student student : students){
            if (student.getGPA() >= 4.75){
                firstHonorStudents.add(student);
            } else if (student.getGPA() < 4.75 && student.getGPA() >= 4.25) {
                secondHonorStudents.add(student);
            }
        }
        return new HonorsResponse(firstHonorStudents, secondHonorStudents);
    }

    @GetMapping("/get-students/grater-than-gpa-avg")
    public ArrayList<Student> studentsGreaterThanAvgGPA(){
        double sum = 0;
        ArrayList<Student> studentsGraterThanAvgGPA = new ArrayList<>();
        for (Student student : students){
            sum += student.getGPA();
        }

        double avg = sum / students.size();

        for (Student stuGrater : students){
            if (stuGrater.getGPA() > avg){
                studentsGraterThanAvgGPA.add(stuGrater);
            }
        }

        return studentsGraterThanAvgGPA;
    }
}
