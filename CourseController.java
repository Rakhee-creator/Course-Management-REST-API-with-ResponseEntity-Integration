package com.rakhee.hello_spring;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class CourseController {
    List<CourseManagement> courses = new ArrayList<>();

    @GetMapping ("/courses")
     //public List<CourseManagement> getcourses()
    public ResponseEntity <List<CourseManagement>>getcourses()
    {
        //return courses;
        return ResponseEntity.status(HttpStatus.OK).body(courses);
         }

    @PostMapping("/courses")
    //public CourseManagement createcourses(@RequestBody CourseManagement puthere) {
        //public Object createcourses(@RequestBody CourseManagement puthere) {
        public ResponseEntity<CourseManagement> createcourses(@RequestBody CourseManagement puthere){
        for (CourseManagement c : courses) {
            if(c.getId() == puthere.getId()) {
                //return null;
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
                //return ResponseEntity.status(409).build();
            }}
        courses.add(puthere);
        //return puthere;
        //return ResponseEntity.status(201).body(puthere);}
        return ResponseEntity.status(HttpStatus.CREATED).body(puthere);}
    @GetMapping("/id")
//public CourseManagement byid(@RequestParam int id ) {
  //public Object byid(@RequestParam int id ) {
        public ResponseEntity<CourseManagement>byid(@RequestParam int id ) {
        for (CourseManagement c : courses) {
            if (id== c.getId()) {
                //return c;
                //return  ResponseEntity.status(200).body(c);
                return ResponseEntity.ok(c);
            }
        }
        //return null;
        return ResponseEntity.status(404).build();
    }

    @PutMapping("/{id}")
    //public CourseManagement updatecourse
    //public Object updatecourse
    public ResponseEntity<CourseManagement> updatecourse
            (@PathVariable int id, @RequestBody CourseManagement update) {
        for (CourseManagement c : courses) {
            if (c.getId() == id) {
                c.setCourseName(update.getCourseName());
                //return c;
                return  ResponseEntity.status(200).body(c);
                //return  ResponseEntity.status(200).build(c);
                //return  ResponseEntity.status(HttpStatus.OK).body(c);
            }
        }
        //return null;
        //return  ResponseEntity.status(404).build();
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/course/{id}")
    public Object deletebyid (@PathVariable int id) {
        courses.removeIf(s -> s.getId() == id);
        //return 1;
//        return "Course with id" +id+ "deleted";
        //return ResponseEntity.status(200).build();
        return  ResponseEntity.status(HttpStatus.OK).body("Course with id " +id+ " deleted");

    }
}


