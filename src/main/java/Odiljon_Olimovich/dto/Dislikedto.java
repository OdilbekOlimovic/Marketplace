package Odiljon_Olimovich.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dislikedto {
    private Long count;
    @CreatedDate
    private LocalDateTime created_date;
}
