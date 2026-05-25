package loggit.vti.dtn2509.controller;

import jakarta.validation.Valid;
import loggit.vti.dtn2509.common.BaseResponse;
import loggit.vti.dtn2509.dto.request.UserDTO;
import loggit.vti.dtn2509.dto.UserFilter;
import loggit.vti.dtn2509.dto.request.UserRequestUpdate;
import loggit.vti.dtn2509.dto.response.UserResponse;
import loggit.vti.dtn2509.entity.User;
import loggit.vti.dtn2509.service.impl.UserService;
import loggit.vti.dtn2509.service.interfaces.IUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping(path = "/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @GetMapping()
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<BaseResponse<List<UserResponse>>> getAllUsers(Pageable pageable) {
        return ResponseEntity.ok(BaseResponse.toPage(200, "Get all users successfully", userService.getAllUsers(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<UserResponse>> getUserById(@PathVariable int id) {
        return ResponseEntity.ok(new BaseResponse<>(200, userService.getUserById(id), "Get user by id successfully"));
    }

    @PostMapping()
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<BaseResponse<User>> createUser(@RequestBody @Valid UserDTO user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(201, userService.createUser(user), "Create user successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<User>> updateUser(@RequestBody @Valid UserRequestUpdate user, @PathVariable int id) {
        return ResponseEntity.ok(new BaseResponse<>(200, userService.updateUser(user, id), "Update user successfully"));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/find-by-name")
    public ResponseEntity<BaseResponse<List<UserResponse>>> findUserByName(@RequestParam String name) {
        return ResponseEntity.ok(new BaseResponse<>(200, userService.findUserByName(name), "Find user by name successfully"));
    }

//    @GetMapping("/search1")
//    public ResponseEntity<BaseResponse<List<User>>> searchUsers(@RequestParam(required = false) String username, @RequestParam(required = false) String name, @RequestParam(required = false) String role) {
//        return ResponseEntity.ok(new BaseResponse<>(200, userService.searchUsers(username, name, role), "Find users successfully"));
//    }

    @GetMapping("/search-by-department")
    public ResponseEntity<BaseResponse<List<UserResponse>>> searchUsersByDepartment(@RequestParam String departmentName) {
        return ResponseEntity.ok(new BaseResponse<>(200, userService.searchUsersByDepartment(departmentName), "Find users by department successfully"));
    }

    @GetMapping("/search")
    public BaseResponse<List<UserResponse>> search(UserFilter userFilter) {
        return new BaseResponse<>(200, userService.searchUsers(userFilter), "Find users successfully");
    }
}
