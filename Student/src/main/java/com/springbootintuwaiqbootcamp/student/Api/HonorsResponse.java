package com.springbootintuwaiqbootcamp.student.Api;

import com.springbootintuwaiqbootcamp.student.Model.Student;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class HonorsResponse {
    private ArrayList<Student> firstHonors;
    private ArrayList<Student> secondHonors;
}
