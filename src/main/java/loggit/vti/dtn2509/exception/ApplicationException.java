package loggit.vti.dtn2509.exception;

import org.springframework.stereotype.Component;


public class ApplicationException extends RuntimeException{
    private int code;
    private int httpStatus;

    public ApplicationException(int code, int httpStatus, String message) {
        super(message);
        this.code = code;
        this.httpStatus = httpStatus;
    }
}
