package loggit.vti.dtn2509.exception;

import org.springframework.stereotype.Component;


public class ApplicationError {
    public static ApplicationException USER_USERNAME_EXISTED = new ApplicationException(400001, 400, "Username existed");
    public static ApplicationException USER_NOT_FOUND = new ApplicationException(404001, 404, "User not found");
    public static ApplicationException DEPARTMENT_NOT_FOUND = new ApplicationException(404002, 404, "Department not found");
    public static ApplicationException ROLE_NOT_EXISTED = new ApplicationException(404003, 404, "Role not existed");
    public static ApplicationException USER_USERNAME_NOT_UPDATED = new ApplicationException(400002, 400, "Username not updated");
}
