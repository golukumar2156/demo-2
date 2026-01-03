package com.example.demo.mapper;

import com.example.demo.Dto.EmpDto;
import com.example.demo.modal.Employee;

public class Empmapper {
     public static EmpDto toDTO(Employee emp) {
    	  EmpDto ob=new EmpDto();
    	   ob.setName(emp.getName());
    	   ob.setRole(emp.getRole());
    	   ob.setSal(emp.getSal());
    	  return ob;
     }
     
     public static Employee toEntity(EmpDto empDto) {
    	   Employee emp=new Employee();
    	   emp.setName(empDto.getName());
    	   emp.setRole(empDto.getRole());
    	   emp.setSal(empDto.getSal());
    	   return emp;
     }
}
