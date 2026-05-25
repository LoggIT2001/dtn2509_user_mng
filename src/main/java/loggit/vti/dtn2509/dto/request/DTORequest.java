package loggit.vti.dtn2509.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import loggit.vti.dtn2509.dto.Items;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DTORequest {
    private List<Items> items;

    @NotEmpty(message = "Discount code must not be empty")
    private String discountCode;

    @PastOrPresent(message = "Created date must be in the past or present")
    private LocalDate created;

    @Positive(message = "Total amount must be positive")
    private float totalAmount;
}
