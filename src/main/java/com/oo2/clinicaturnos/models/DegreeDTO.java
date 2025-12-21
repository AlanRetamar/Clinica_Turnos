package com.oo2.clinicaturnos.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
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
    
    @Size(min=3, max=12)
    private String institution;
    
    @Min(3)
    private int year;
       
}
