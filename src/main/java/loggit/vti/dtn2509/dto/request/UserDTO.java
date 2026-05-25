package loggit.vti.dtn2509.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    @NotBlank(message = "Username must not be blank")
    private String username;

    @NotEmpty(message = "Password must not be empty")
    private String password;

    @NotEmpty(message = "First name must not be empty")
    private String firstName;

    @NotEmpty(message = ("Last name must not be empty"))
    private String lastName;

    @Positive(message = "Department ID must be a positive integer")
    private String role;

    private Integer departmentId;
}
