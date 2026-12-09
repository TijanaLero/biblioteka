package rs.biblioteka.biblioteka.advice;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiExceptionResponse {

    private  String poruka;
    private LocalDateTime vrijeme;
}
