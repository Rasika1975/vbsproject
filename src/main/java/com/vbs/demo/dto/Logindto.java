package com.vbs.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Logindto {    //because ye frontend se 3 input aa rahe hai to save karne ke liye class chayri
    String username;
    String password;
    String role;
}
