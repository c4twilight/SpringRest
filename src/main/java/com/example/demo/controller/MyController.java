package com.example.demo.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.apache.commons.codec.binary.Hex;

@RestController
@RequestMapping("/talib")
public class MyController {
	private final Logger logger = LoggerFactory.getLogger(getClass());
	/*
	  @Value("#{'${canNumbers}'.split(',')}") 
	  private List<String> canNumberList;
	 

	@Value("${canNumw}")
	private String canNumw;
	
	*/
	
	@Value("#{PropertySplitter.toSet('${canNumw}')}")
	private Set<String> canlistSet;

	@Value("${key}")
	private String key;
	@Value("#{${valuesMap}}")
	private Map<String, String> valuesMap;

	@GetMapping("/home/{vin}")
	public String getHome(@PathVariable("vin") int a) {
		/*
		 * String[] list = canNumw.split(","); List<String> items =
		 * Arrays.asList(canNumw.split(",")); Set<String> set =
		 * Stream.of(canNumw.trim().split("\\s*,\\s*")).collect(Collectors.toSet());
		 */
//		System.out.println(canNumberList);
//		Set<String> set = canlist(canNumw);
//	    System.out.println(set.contains("020748"));

		System.out.println(canlistSet);
		System.out.println(valuesMap);
		return "talib chal gya" + a;
	}

	public Set<String> canlist(String canNumw) {
		return Stream.of(canNumw.trim().split("\\s*,\\s*")).collect(Collectors.toSet());
	}

	@GetMapping("/encode/{data}")
	public ResponseEntity<?> hashGenerate(@PathVariable(value = "data") String data) {
		if (data == null) {
			return null;
		}
		try {
			Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
			SecretKeySpec secret_key = new SecretKeySpec(key.getBytes("UTF-8"), "HmacSHA256");
			sha256_HMAC.init(secret_key);
			String Value = Hex.encodeHexString(sha256_HMAC.doFinal(data.getBytes("UTF-8")));
			return new ResponseEntity<>(Value.toUpperCase(), HttpStatus.OK);
		} catch (Exception e) {
			logger.error("failed to encode key: " + key + " and data: " + data);
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}

}
