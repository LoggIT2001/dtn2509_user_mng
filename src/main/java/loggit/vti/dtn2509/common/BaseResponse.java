package loggit.vti.dtn2509.common;

import lombok.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class BaseResponse<T>{
    private Integer code;
    private T data;
    private String message;
    private Metadata metadata;

    public BaseResponse(T data, String message) {
        this.data = data;
        this.message = message;
    }

    public BaseResponse(Integer code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public static <T> BaseResponse<List<T>> toPage(Integer code, String message, Page page) {
        BaseResponse<List<T>> response = new BaseResponse<List<T>>();
        response.setCode(code);
        response.setMessage(message);
        response.setData(page.getContent());
        response.setMetadata(new Metadata(page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages()));
        return response;
    }
}
