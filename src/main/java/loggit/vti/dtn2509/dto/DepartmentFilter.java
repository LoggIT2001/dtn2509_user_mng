package loggit.vti.dtn2509.dto;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentFilter {
    private String name;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "startDate must be yyyy-MM-dd")
    private String start;
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "endDate must be yyyy-MM-dd")
    private String end;

    public Instant getStartDate() {
        if (start == null || start.isBlank()) return null;
        LocalDate d = LocalDate.parse(start, DateTimeFormatter.ISO_LOCAL_DATE);
        return d.atStartOfDay(ZoneOffset.UTC).toInstant();
    }

    public Instant getEndDate() {
        if (end == null || end.isBlank()) return null;
        LocalDate d = LocalDate.parse(end, DateTimeFormatter.ISO_LOCAL_DATE);
        return d.atStartOfDay(ZoneOffset.UTC).toInstant();
    }

//    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
//    @Pattern(regexp = "yyyy-MM-dd", message = "Create date must be in the format YYYY-MM-DD")
//    private Instant startDate;
//    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
//    @Pattern(regexp = "yyyy-MM-dd", message = "Create date must be in the format YYYY-MM-DD")
//    private Instant endDate;
}
