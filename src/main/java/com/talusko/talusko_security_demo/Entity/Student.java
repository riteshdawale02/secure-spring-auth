package com.talusko.talusko_security_demo.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Student {
    private int id;
    private String name;
    private int marks;    
}
