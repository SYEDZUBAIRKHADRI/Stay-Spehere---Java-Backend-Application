package com.zubair.hotelhunt.dto;

import com.zubair.hotelhunt.entities.Gender;
import com.zubair.hotelhunt.entities.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class GuestDto {

    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
    private LocalDate createdAt;
}
