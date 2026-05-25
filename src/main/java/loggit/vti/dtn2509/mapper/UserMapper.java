package loggit.vti.dtn2509.mapper;

import loggit.vti.dtn2509.dto.request.UserDTO;
import loggit.vti.dtn2509.dto.request.UserRequestUpdate;
import loggit.vti.dtn2509.dto.response.UserResponse;
import loggit.vti.dtn2509.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "departmentId", source = "department.id")

    UserResponse toUserResponse(User user);
    List<UserResponse> toUserResponses(List<User> users);
    User toUserSave(UserDTO userDTO);
    void toUserUpdate(UserRequestUpdate userRequestUpdate, @MappingTarget User updateUser);

    default Page<UserResponse> toUserResponsePage(Page<User> users) {
        return users.map(this::toUserResponse);
    }
}
