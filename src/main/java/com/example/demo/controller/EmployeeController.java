package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.EmpDto;
import com.example.demo.servImpl.EmpServiceImpl;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/Emp")
@AllArgsConstructor
public class EmployeeController {

    private final EmpServiceImpl empServiceImpl;

    @PostMapping("/create")
    public ResponseEntity<EmpDto> createemp(@RequestBody EmpDto emp){
    	       EmpDto emps= empServiceImpl.createEmp(emp);
    	       return new ResponseEntity<>(emps,HttpStatus.CREATED);
    }
    
    @GetMapping("/{ID}")
    public ResponseEntity<EmpDto> getAllemp(@PathVariable("ID") Long id){
    	     EmpDto emps=empServiceImpl.getEmployee(id);
    	     return ResponseEntity.ok(emps);
    }
    
    @PutMapping("/update/{ID}")
    public ResponseEntity<EmpDto> updateEmps(@RequestBody EmpDto dto,@PathVariable("ID") Long id){
    	      EmpDto emps=empServiceImpl.updateEmp(dto, id);
    	      return ResponseEntity.ok(emps);
    }
    
    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<Void> deleteEmp(@PathVariable("ID") Long id){
    	      empServiceImpl.deleteEmp(id);
    	      return new ResponseEntity<>(HttpStatus.NO_CONTENT);  
//  means... HTTP Status Code = 204 (No Content)
//    	       Response Body = empty (kuch bhi return nahi hota)
//  Or...=>  	      return ResponseEntity.noContent().build(); 
    }
    
}
