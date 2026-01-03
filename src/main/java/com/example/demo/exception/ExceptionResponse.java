package com.example.demo.exception;

import lombok.Data;

@Data
public class ExceptionResponse {
  private int statuCode;
  private String msge;
  public ExceptionResponse(int statuCode, String msge) {
	this.statuCode = statuCode;
	this.msge = msge;
  }  
}
