package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
//import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
@RestController
public class Testcontroller {

	@Autowired
	RestTemplate restTemplate;
	

    private static final Logger LOGGER = Logger.getLogger(Testcontroller.class.getName());
                                        // LOGGER.setLevel(Level.INFO);
	@GetMapping(value ={"/myapi", "/yourapi" }, produces = "application/json")
	ResponseEntity<?> myapi(){
		// it working for string class but not for object ...dk why?
		 // set logging level to INFO
		LOGGER.info("Entering myMethod");
		myLog("Entering myMethod");
		StopWatch stopWatch = new StopWatch();
        stopWatch.start();
		ResponseEntity<?> response = restTemplate.exchange("https://run.mocky.io/v3/d3cd93d1-1dbc-42f1-8a22-df03db8bb38b",HttpMethod.GET,null,Object.class);
		stopWatch.stop();
		LOGGER.info("Time taken to execute the API: " + stopWatch.getTotalTimeMillis() + " ms");
		Object object = response.getBody();
		
		@SuppressWarnings("unchecked")
		HashMap<String, Object> root = (HashMap<String, Object>) object;
		@SuppressWarnings("unchecked")
		List<Object> list = (List<Object>)root.get("employees");

		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	void mapper(Object object){
		
	}
	void myLog(String msg) {
        StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTraceElements[2];
        String logMessage = String.format("[%s:%s:%d] %s",
            stackTraceElement.getClassName(),
            stackTraceElement.getMethodName(),
            stackTraceElement.getLineNumber(),
            msg);
        LOGGER.info(logMessage);
    }
	
}
