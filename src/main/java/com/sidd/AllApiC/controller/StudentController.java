package com.sidd.AllApiC.controller;
import com.sidd.AllApiC.entity.Student;
import com.sidd.AllApiC.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
 public class StudentController {
    @Autowired
    StudentService service;
    @PostMapping("/save")
    public Object save(
            @RequestBody(required = false) Student s
    ){ try{
        return service.save(s);
    }catch(Exception e){
        return e.getMessage(); }
    }
    @GetMapping("/get")
    public Object getAll(){
        try{
            return service.getAll();
        }catch(Exception e){
            return e.getMessage(); }
    }
    @GetMapping("/get/{id}")
    public Object getById(
            @PathVariable long id
    ){ try{
        return service.getById(id);
    }catch(Exception e){
        return e.getMessage(); }
    } @PutMapping("/update/{id}")
    public Object update(
            @PathVariable long id,
            @RequestBody
                    (required = false) Student s
    ){ try{
        return service.update(id,s);
    }catch(Exception e){
        return e.getMessage(); }
    } @PatchMapping("/patch/{id}")
    public Object patch(
            @PathVariable long id,
            @RequestBody(required = false) Student s
    ){ try{
        return service.patch(id,s);
    }catch(Exception e){
        return e.getMessage(); }
    } @DeleteMapping("/delete/{id}")
    public Object delete(
            @PathVariable long id
    ) {
        try {
            return service.delete(id);
        } catch (Exception e) {
            return e.getMessage();
        }
    } }