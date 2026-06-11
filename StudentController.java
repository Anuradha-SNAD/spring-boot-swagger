package org.snad.SpringBootDay2.controller;

import java.util.List;

import org.snad.SpringBootDay2.Service.StudentServices;
import org.snad.SpringBootDay2.dto.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
@Tag(
	name ="Student API's",
	description = "Student Management System APIs"
	)
public class StudentController {
	@Autowired
	StudentServices studentServices;
	
	@Operation(
			summary = "Save Student",
			description = "Stores Student Data Into Database"
			)
	@PostMapping("/save")
	public Student save(@Valid @RequestBody Student student) {
		return studentServices.save(student);
	}
	
	@Operation(
			summary = "FetchAll Students",
			description = "Returns All Students"
			)
	@GetMapping("/findAll")
	public List<Student> findAll(){
		return studentServices.findAll();
	}
	
	@Operation(
			summary = "Fetch Student By Id",
			description = "Return Student Based On Id"
			)
	@GetMapping("/findById/{id}")
	public Student findById(@PathVariable int id) {
		return studentServices.fetchId(id);
	}
	
	@Operation(
			summary = "Fetch Student By Name",
			description = "Return Student Based On Name"
			)
	@GetMapping("/findByName/{name}")
	public List<Student> findByName(@PathVariable String name) {
		return studentServices.findByStudentName(name);
	}
	
	@Operation(
			summary = "Fetch Student By Marks",
			description = "Return Student Based On Marks"
			)
	@GetMapping("/findByMarks/{marks}")
	public List<Student> findByMarks(@PathVariable int marks) {
		return studentServices.findByStudentMarks(marks);
	}
	
	@Operation(
			summary = "Delete Student By Id"
			)
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		studentServices.delete(id);
		return "Deleted Successfully";
	}
	
	@Operation(
			summary = "Update Name By Id",
			description = "Return Updated Student Name Based On Id"
			)
	@PutMapping("/updateName/{id}/{name}")
	public Student updateName(@PathVariable int id, @PathVariable String name) {
		return studentServices.updateName(id, name);
	}
	
	@Operation(
			summary = "Update Marks By Id",
			description = "Return Updated Student Marks Based On Id"
			)
	@PutMapping("/updatemarks/{id}/{marks}")
	public Student updateMarks(@PathVariable int id, @PathVariable int marks) {
		return studentServices.updateMarks(id, marks);
	}

}
