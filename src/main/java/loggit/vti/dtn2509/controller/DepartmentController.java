package loggit.vti.dtn2509.controller;

import jakarta.validation.Valid;
import loggit.vti.dtn2509.common.BaseResponse;
import loggit.vti.dtn2509.dto.request.DepartmentDTO;
import loggit.vti.dtn2509.dto.DepartmentFilter;
import loggit.vti.dtn2509.dto.response.DepartmentResponse;
import loggit.vti.dtn2509.entity.Department;
import loggit.vti.dtn2509.service.impl.DepartmentService;
import loggit.vti.dtn2509.service.interfaces.IDepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final IDepartmentService departmentService;

    @GetMapping()
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<BaseResponse<List<DepartmentResponse>>> getAllDepartments() {
        return ResponseEntity.ok(new BaseResponse<>(200, departmentService.getAllDepartments(), "Get all departments successfully"));
    }

    @PostMapping()
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<BaseResponse<Department>> createDepartment(@RequestBody @Valid DepartmentDTO department) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(201, departmentService.createDepartment(department), "Create department successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Department>> updateDepartment(@RequestBody @Valid DepartmentDTO department, @PathVariable int id) {
         return ResponseEntity.ok(new BaseResponse<>(200, departmentService.updateDepartment(department, id), "Update department successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable int id) {
        departmentService.deleteDepartmentById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search-by-name")
    public ResponseEntity<BaseResponse<DepartmentResponse>> searchDepartments(@RequestParam String name) {
        return ResponseEntity.ok(new BaseResponse<>(200, departmentService.searchDepartmentsByName(name), "Search departments successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<List<DepartmentResponse>>> searchDepartments(DepartmentFilter departmentFilter) {
        return ResponseEntity.ok(new BaseResponse<>(200, departmentService.searchDepartments(departmentFilter), "Search departments successfully"));
    }

}
