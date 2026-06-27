package com.sidd.AllApiC.service;

import com.sidd.AllApiC.entity.Student;

import java.util.List;

public interface StudentService {
    Student save(Student s);

    List<Student> getAll();

    Student update(long id, Student s);

    Student patch(long id, Student s);

    Student getById(long id);

    String delete(long id);
}
