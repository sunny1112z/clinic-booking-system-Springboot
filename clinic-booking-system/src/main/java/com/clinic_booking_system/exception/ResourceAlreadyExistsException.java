package com.clinic_booking_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ResourceAlreadyExistsException  extends RuntimeException{
 public  ResourceAlreadyExistsException(String resourceName,String value){
     super(resourceName +" " + value +" is already exits");
 }
}
