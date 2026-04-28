package com.advpro.profiling.tutorial.service;

import com.advpro.profiling.tutorial.model.Student;
import com.advpro.profiling.tutorial.model.StudentCourse;
import com.advpro.profiling.tutorial.repository.StudentCourseRepository;
import com.advpro.profiling.tutorial.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author muhammad.khadafi
 */
@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentCourseRepository studentCourseRepository;

//    public List<StudentCourse> getAllStudentsWithCourses() {
//        List<Student> students = studentRepository.findAll();
//        List<StudentCourse> studentCourses = new ArrayList<>();
//        for (Student student : students) {
//            List<StudentCourse> studentCoursesByStudent = studentCourseRepository.findByStudentId(student.getId());
//            for (StudentCourse studentCourseByStudent : studentCoursesByStudent) {
//                StudentCourse studentCourse = new StudentCourse();
//                studentCourse.setStudent(student);
//                studentCourse.setCourse(studentCourseByStudent.getCourse());
//                studentCourses.add(studentCourse);
//            }
//        }
//        return studentCourses;
//    }

    public List<StudentCourse> getAllStudentsWithCourses() {
        List<Student> students = studentRepository.findAll();
        List<StudentCourse> allStudentCourses = studentCourseRepository.findAll(); // Ambil semua data sekaligus di luar loop

        List<StudentCourse> result = new ArrayList<>();

        // Gunakan Map untuk mempercepat pencarian data di memori daripada query ke DB di dalam loop
        Map<Long, List<StudentCourse>> courseMap = allStudentCourses.stream()
                .collect(Collectors.groupingBy(sc -> sc.getStudent().getId()));

        for (Student student : students) {
            List<StudentCourse> studentCoursesByStudent = courseMap.getOrDefault(student.getId(), Collections.emptyList());
            for (StudentCourse sc : studentCoursesByStudent) {
                StudentCourse newSc = new StudentCourse();
                newSc.setStudent(student);
                newSc.setCourse(sc.getCourse());
                result.add(newSc);
            }
        }
        return result;
    }

//    public Optional<Student> findStudentWithHighestGpa() {
//        List<Student> students = studentRepository.findAll();
//        Student highestGpaStudent = null;
//        double highestGpa = 0.0;
//        for (Student student : students) {
//            if (student.getGpa() > highestGpa) {
//                highestGpa = student.getGpa();
//                highestGpaStudent = student;
//            }
//        }
//        return Optional.ofNullable(highestGpaStudent);
//    }

    public Optional<Student> findStudentWithHighestGpa() {
        return studentRepository.findTopByOrderByGpaDesc();
    }

//    public String joinStudentNames() {
//        List<Student> students = studentRepository.findAll();
//        String result = "";
//        for (Student student : students) {
//            result += student.getName() + ", ";
//        }
//        return result.substring(0, result.length() - 2);
//    }

    public String joinStudentNames() {
        List<Student> students = studentRepository.findAll();
        // Menggunakan Collectors.joining untuk efisiensi tinggi
        return students.stream()
                .map(Student::getName)
                .collect(Collectors.joining(", "));
    }
}

