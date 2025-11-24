package com.lab10.Job_Seeking_System.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "title must not be empty")
    @Size(min = 5, message = "title must be at least 5 characters long")
    @Column(columnDefinition = "Varchar(40) not null check(LENGTH(title) > 4)")
    private String title;

    @NotBlank(message = "description must not be empty")
    @Column(columnDefinition = "Varchar(249) not null")
    private String description;

    @NotBlank(message = "location must not be empty")
    @Column(columnDefinition = "Varchar(100) not null")
    private String location;

    @NotNull(message = "salary must not be null")
    @Positive(message = "salary must be a positive number")
    @Column(columnDefinition = "double not null check(salary > 0)")
    private Double salary;

    @NotNull(message = "posting date must not be null")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime postingDate;
}
