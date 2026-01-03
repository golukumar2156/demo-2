package com.example.demo.servImpl;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.EmpDto;
import com.example.demo.exception.AlreadyExistException;
import com.example.demo.exception.NosuchFoundsExcepttion;
import com.example.demo.mapper.Empmapper;
import com.example.demo.modal.Employee;
import com.example.demo.repo.EmpRepository;
import com.example.demo.serv.EmpService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class EmpServiceImpl  implements EmpService{
	
  private final EmpRepository empRepository;
	

	@Override
	public EmpDto createEmp(EmpDto dto) {
	    if (empRepository.existsByName(dto.getName())) {
	        throw new AlreadyExistException("Data is already present!");
	    }
        Employee em= Empmapper.toEntity(dto);
	    Employee saved =empRepository.save(em);
	    return Empmapper.toDTO(saved);
	}

	@Override
	public EmpDto getEmployee(Long Id) {
		Employee emp=empRepository.findById(Id).orElseThrow(()->
		   new NosuchFoundsExcepttion("EMp is not found")
				);
		return Empmapper.toDTO(emp);
	}

	@Override
	public EmpDto updateEmp(EmpDto dto, Long id) {

	    Employee emp = empRepository.findById(id)
	            .orElseThrow(() ->
	                    new NosuchFoundsExcepttion("Employee not found with id: " + id)
	            );
	    if (dto.getName() != null) {
	        emp.setName(dto.getName());
	    }
	    if (dto.getRole() != null) {
	        emp.setRole(dto.getRole());
	    }
	    if (dto.getSal() != 0) {
	        emp.setSal(dto.getSal());
	    }
	    Employee updated = empRepository.save(emp);
	    return Empmapper.toDTO(updated);
	}


	@Override
	public void deleteEmp(Long Id) {
		Employee emp=empRepository.findById(Id).orElseThrow(()->
		    new NosuchFoundsExcepttion("Employee is not found")
				);
		empRepository.delete(emp);
	}


}
