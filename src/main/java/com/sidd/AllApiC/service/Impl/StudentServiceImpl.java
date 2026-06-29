package com.sidd.AllApiC.service.Impl;

import com.sidd.AllApiC.entity.Student;
import com.sidd.AllApiC.repositery.StudentRepo;
import com.sidd.AllApiC.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepo repo;

    @Override
    public Student save(Student s) {
        try {
            if (s == null) {
                throw new RuntimeException("data is null");
            }
            if (s.getName() == null) {
                throw new RuntimeException("name is null");
            }
            if (s.getName().trim().isEmpty()) {
                throw new RuntimeException("name is empty");
            }
            if (s.getEmail() == null) {
                throw new RuntimeException("email is null");
            }
            if (s.getEmail().trim().isEmpty()) {
                throw new RuntimeException("email is empty");
            }
            return repo.save(s);
        } catch (Exception e) {
             throw new RuntimeException((e.getMessage()));
        }
    }

    @Override
    public List<Student> getAll() {
        try {
            List<Student> list = repo.getActiveStudent();
            if(list.isEmpty()){
                throw new RuntimeException("Students not found");
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException((e.getMessage()));
        }
    }

    @Override
    public Student update(long id, Student s) {
        try {
            Student t = repo.findById(id).orElse(null);
            if (t == null) {
                throw new RuntimeException("id not found");
            }
            if (s == null) {
                throw new RuntimeException("data is null");
            }
            if (s.getName() == null) {
                throw new RuntimeException("name is null");
            }
            if (s.getName().trim().isEmpty()) {
                throw new RuntimeException("data is empty");
            }
            t.setName(s.getName());
            t.setEmail(s.getEmail());
            return repo.save(t);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Student patch(long id, Student s) {
        try {
            Student old = repo.findById(id).orElse(null);
            if (old == null) {
                throw new RuntimeException("id not found");
            }
            if (s == null) {
                throw new RuntimeException("data is null");
            }
            if (s.getName() == null && s.getEmail() == null) {
                throw new RuntimeException("nothing to update");
            }
            if (s.getName() != null) {
                if (s.getName().trim().isEmpty()) {
                    throw new RuntimeException("name is empty");
                }
                old.setName(s.getName());
            }
            if (s.getEmail() != null) {
                if (s.getEmail().trim().isEmpty()) {
                    throw new RuntimeException("email is empty");
                }
                old.setEmail(s.getEmail());
            }
            return repo.save(old);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Student getById(long id){
        try{
            Student s=repo.findById(id).orElse(null);
            if(s==null){
                throw new RuntimeException("id not found");
            }
            return s;
        }catch(Exception e){
            throw new RuntimeException(
                    e.getMessage()
            );
        }
    }

    @Override
    public String delete(long id) {
        try {
            if (!repo.existsById(id)) {
                throw new RuntimeException("id not found");
            }
            repo.softDelete(id);
            return " soft delete successfully...";
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
