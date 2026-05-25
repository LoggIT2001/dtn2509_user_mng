package loggit.vti.dtn2509.service.interfaces;

import loggit.vti.dtn2509.dto.request.UserDTO;
import loggit.vti.dtn2509.dto.UserFilter;
import loggit.vti.dtn2509.dto.request.UserRequestUpdate;
import loggit.vti.dtn2509.dto.response.UserResponse;
import loggit.vti.dtn2509.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface IUserService {
    Page<UserResponse> getAllUsers(Pageable pageable);
    User createUser(UserDTO user);
    User updateUser(UserRequestUpdate user, int id);
    void deleteUser(int id);
    UserResponse getUserById(@PathVariable int id);
    List<UserResponse> findUserByName(String name);
//    List<User> searchUsers(String username, String name, String role);
    List<UserResponse> searchUsersByDepartment(String departmentName);

    List<UserResponse> searchUsers(UserFilter userFilter);
}
