package com.sagar.App.DTO;

import com.sagar.App.Entity.Gender;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentDTO {
    private String StudentName;
    private int Age;
    private Gender Gender;
    private String Address;
}