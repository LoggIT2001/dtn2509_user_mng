package loggit.vti.dtn2509.mapper;

import loggit.vti.dtn2509.dto.request.DepartmentDTO;
import loggit.vti.dtn2509.dto.response.DepartmentResponse;
import loggit.vti.dtn2509.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    @Mapping(target = "users", source = "users")

    DepartmentResponse toDepartmentResponse(Department department);
    List<DepartmentResponse> toDepartmentResponseList(List<Department> departments);

    Department toDepartmentSave(DepartmentDTO departmentDTO);
    void toDepartmentUpdate(DepartmentDTO departmentDTO, @MappingTarget Department department);
}
