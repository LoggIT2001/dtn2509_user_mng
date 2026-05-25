package loggit.vti.dtn2509.dto.request;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {

    @NotEmpty(message = "Department name must not be empty")
    private String name;

    @PastOrPresent(message = "Create date must be in the past or present")
    private LocalDate createDate;
}
