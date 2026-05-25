package loggit.vti.dtn2509.service.interfaces;

import loggit.vti.dtn2509.dto.request.DepartmentDTO;
import loggit.vti.dtn2509.dto.DepartmentFilter;
import loggit.vti.dtn2509.dto.response.DepartmentResponse;
import loggit.vti.dtn2509.entity.Department;

import java.util.List;

public interface IDepartmentService {
    List<DepartmentResponse> getAllDepartments();
    Department createDepartment(DepartmentDTO department);
    Department updateDepartment(DepartmentDTO department, int id);
    void deleteDepartmentById(int id);
    DepartmentResponse searchDepartmentsByName(String name);
    List<DepartmentResponse> searchDepartments(DepartmentFilter departmentFilter);
}
