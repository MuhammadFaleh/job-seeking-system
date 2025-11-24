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
public class JobApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "user id must not be empty")
    @Column(columnDefinition = "int not null")
    private Integer userID;

    @NotNull(message = "job post id must not be empty")
    @Column(columnDefinition = "int not null")
    private Integer jobPostID;
}
