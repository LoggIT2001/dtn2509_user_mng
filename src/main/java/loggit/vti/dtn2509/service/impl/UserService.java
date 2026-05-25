package loggit.vti.dtn2509.service.impl;

import loggit.vti.dtn2509.dto.request.UserDTO;
import loggit.vti.dtn2509.dto.UserFilter;
import loggit.vti.dtn2509.dto.request.UserRequestUpdate;
import loggit.vti.dtn2509.dto.response.UserResponse;
import loggit.vti.dtn2509.entity.Department;
import loggit.vti.dtn2509.entity.User;
import loggit.vti.dtn2509.exception.ApplicationError;
import loggit.vti.dtn2509.mapper.UserMapper;
import loggit.vti.dtn2509.repository.DepartmentRepository;
import loggit.vti.dtn2509.repository.UserRepository;
import loggit.vti.dtn2509.service.interfaces.IUserService;
import loggit.vti.dtn2509.specification.UserSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return userMapper.toUserResponsePage(users);
    }

    @Override
    @Transactional
    public User createUser(UserDTO user) {
        // validate du lieu

        User checkExistsUser = userRepository.findByUsername(user.getUsername()).orElse(null);
        if(checkExistsUser != null){
            throw ApplicationError.USER_USERNAME_EXISTED;
        }

        Optional<Department> departmentOptional = departmentRepository.findById(user.getDepartmentId());
        validUser(user.getRole(), user.getDepartmentId(), departmentOptional);

        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        return userRepository.save(userMapper.toUserSave(user));
    }

    @Override
    @Transactional
    public User updateUser(UserRequestUpdate user, int id) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser == null){
             throw ApplicationError.USER_NOT_FOUND;
        }
        Optional<Department> departmentOptional = departmentRepository.findById(user.getDepartmentId());
        validUser(user.getRole(), user.getDepartmentId(), departmentOptional);

         User updatedUser = existingUser.get();
         userMapper.toUserUpdate(user, updatedUser);

         userRepository.save(updatedUser);
//        userRepository.updateUserTestHQL(updatedUser);
         return updatedUser;
    }

    private static void validUser(String userRole, Integer departmentId, Optional<Department> departmentOptional) {
        if(!userRole.equals("ADMIN") && !userRole.equals("EMPLOYEE") && !userRole.equals("MANAGER")){
            throw ApplicationError.ROLE_NOT_EXISTED;
        }
        if(departmentId != null){
            if(!departmentOptional.isPresent()) {
                throw ApplicationError.DEPARTMENT_NOT_FOUND;
            }
        }
    }

    @Override
    @Transactional
    public void deleteUser(int id) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser == null){
            throw ApplicationError.USER_NOT_FOUND;
        }
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(int id) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser == null){
            throw ApplicationError.USER_NOT_FOUND;
        }
         return userMapper.toUserResponse(existingUser.get());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> findUserByName(String name) {
        List<User> users = userRepository.findByFirstNameAndLastNameHQL("%" + name + "%", "%" + name + "%");
        return userMapper.toUserResponses(users);
    }

//    @Override
//    public List<User> searchUsers(String username, String name, String role) {
//        Specification<User> specification = (root, query, cb) ->{
//            List<Predicate> predicates = new java.util.ArrayList<>();
//
//            // loc neu nhap vao cai gi thi se them cai do vao pre
//            if(username != null && !username.isEmpty()){
//                predicates.add(cb.like(cb.lower(root.get("username")), "%" + username.toLowerCase() + "%"));
//            }
//            if(name != null && !name.isEmpty()) {
//                predicates.add((cb.or(cb.like(cb.lower(root.get("firstName")), "%" + name.toLowerCase() + "%"), cb.like(cb.lower(root.get("lastName")), "%" + name.toLowerCase() + "%"))));
//            }
//            if(role != null && !role.isEmpty()) {
//                predicates.add(cb.like(cb.lower(root.get("role")), "%" + role.toLowerCase() + "%"));
//            }
//
//            if(predicates.isEmpty()){
//                return cb.conjunction(); // lay tat ca neu khong co dieu kien nao duoc cung cap
//            }
//
//            // noi cac field ma nguoi dung nhap vao bang and
//            return cb.and(predicates.toArray(new Predicate[0]));
//        };
//
//        return userRepository.findAll(specification).stream().toList();
//    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> searchUsersByDepartment(String departmentName) {
        Department department = departmentRepository.findByName(departmentName);
        List<User> users = userRepository.findUserByDepartmentId(department.getId());
        return userMapper.toUserResponses(users);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> searchUsers(UserFilter userFilter) {
        String username = userFilter.getUsername();
        String firstName = userFilter.getFirstName();
        String lastName = userFilter.getLastName();
        String role = userFilter.getRole();

        Specification<User> specs = Specification.where(null);
        if(username != null && !username.isBlank()){
            specs = specs.and(UserSpecification.findUserNameLike(username));
        }
        if(firstName != null && !firstName.isBlank()){
            specs = specs.and(UserSpecification.findFirstNameLike(firstName));
        }
        if (lastName != null && !lastName.isBlank()){
            specs = specs.and(UserSpecification.findLastNameLike(lastName));
        }
        if(role != null && !role.isBlank()) {
            specs = specs.and(UserSpecification.findRoleLike(role));
        }

        return userMapper.toUserResponses(userRepository.findAll(specs).stream().toList());
    }
}
