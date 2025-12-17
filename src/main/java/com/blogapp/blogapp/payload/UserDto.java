package com.blogapp.blogapp.payload;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private String name;
    private String email;
    private String password;
    private int age;
    private String gender;
}
