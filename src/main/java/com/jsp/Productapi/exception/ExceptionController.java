package com.jsp.Productapi.exception;

import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;


@RestControllerAdvice
public class ExceptionController {
	
	 @ExceptionHandler(NoResourceFoundException.class)
	    @ResponseStatus(HttpStatus.NOT_FOUND)
	    public Map<String,String> handle(NoResourceFoundException exception)
	    {
	        return Map.of("error","Enter proper path or check url");
	    }

	   @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
	    public Map<String,String> handle(HttpRequestMethodNotSupportedException exception)
	    {
	        return Map.of("error","Select proper method");
	    }
	   
	    @ExceptionHandler(NoSuchElementException.class)
	    @ResponseStatus(HttpStatus.NOT_FOUND)
	    public Map<String,String> handle(NoSuchElementException exception)
	    {
	        return Map.of("error",exception.getMessage());
	    }

	    @ExceptionHandler(IllegalArgumentException.class)
	    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
	    public Map<String,String> handle(IllegalArgumentException exception)
	    {
	        return Map.of("error",exception.getMessage());
	    }
	    
	    
	

}
