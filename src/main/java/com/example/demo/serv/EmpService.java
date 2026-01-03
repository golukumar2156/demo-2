package com.example.demo.serv;

import com.example.demo.Dto.EmpDto;

public interface EmpService {
    EmpDto createEmp(EmpDto emp);
    EmpDto getEmployee(Long Id);
    EmpDto updateEmp(EmpDto emp ,Long Id);
    void deleteEmp(Long Id);
}
