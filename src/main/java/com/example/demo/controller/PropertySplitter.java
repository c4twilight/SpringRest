package com.example.demo.controller;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component("PropertySplitter")
public class PropertySplitter {
	
    public Set<String> toSet(String canNumw) {
        Set<String> set = new HashSet<>();
        if(!canNumw.trim().isEmpty()){
            Collections.addAll(set, canNumw.split(","));
        }

        return set;
    }
}