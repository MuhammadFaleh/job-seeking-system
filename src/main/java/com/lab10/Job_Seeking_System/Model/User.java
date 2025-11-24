package com.lab10.Job_Seeking_System.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "name must not be empty")
    @Size(min = 5, message = "name must be at least 5 characters long")
    @Pattern(regexp = "^\\p{L}*$", message = "name must contain characters")
    @Column(columnDefinition = "Varchar(40) not null check(LENGTH(name) > 4)")
    private String name;

    @NotNull(message = "age must not be null")
    @Positive(message = "age must be a positive number")
    @Column(columnDefinition = "int not null check(age > 0)")
    private Integer age;

    @NotBlank(message = "password must not be empty")
    @Pattern(regexp = "^[0-9]*$", message = "password should be only numbers")
    @Size(min=22, message = "password must be at least 22 character long")
    @Column(columnDefinition = "Varchar(42) not null check(LENGTH(password) > 21)")
    private String password;

    @NotBlank(message = "role must not be empty")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$")
    @Column(columnDefinition = "Varchar(11) not null check(role = 'JOB_SEEKER' or role='EMPLOYER')")
    private String role;
}
