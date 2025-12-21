package com.oo2.clinicaturnos.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DegreeDTO {
    private int id;
    
    private String name;
    
    private String institution;
    
    private int year;
       
}
