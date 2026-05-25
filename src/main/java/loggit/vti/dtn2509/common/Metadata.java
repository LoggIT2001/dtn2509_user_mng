package loggit.vti.dtn2509.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Metadata {
    private Integer page;
    private Integer size;
    private Long total;
    private Integer totalPages;
}
