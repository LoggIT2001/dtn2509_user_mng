package loggit.vti.dtn2509.service.impl;

import loggit.vti.dtn2509.dto.request.DepartmentDTO;
import loggit.vti.dtn2509.dto.DepartmentFilter;
import loggit.vti.dtn2509.dto.response.DepartmentResponse;
import loggit.vti.dtn2509.entity.Department;
import loggit.vti.dtn2509.exception.ApplicationError;
import loggit.vti.dtn2509.mapper.DepartmentMapper;
import loggit.vti.dtn2509.mapper.UserMapper;
import loggit.vti.dtn2509.repository.DepartmentRepository;
import loggit.vti.dtn2509.service.interfaces.IDepartmentService;
import loggit.vti.dtn2509.specification.DepartmentSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentService implements IDepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {
        return departmentMapper.toDepartmentResponseList(departmentRepository.findAll());
    }

    @Override
    @Transactional
    public Department createDepartment(DepartmentDTO department) {
//            validDepartment(department);

        return departmentRepository.save(departmentMapper.toDepartmentSave(department));
    }

    @Override
    @Transactional
    public Department updateDepartment(DepartmentDTO department, int id) {
        Optional<Department> optionalDepartment = departmentRepository.findById(id);
        if(optionalDepartment == null){
            throw ApplicationError.DEPARTMENT_NOT_FOUND;
        }
//        validDepartment(department);

        Department updatedDepartment = optionalDepartment.get();
        departmentMapper.toDepartmentUpdate(department, updatedDepartment);

        departmentRepository.save(updatedDepartment);
        return updatedDepartment;
    }

//    private static void validDepartment(DepartmentDTO department){
//        if(department.getName() == null || department.getName().isEmpty()){
//            throw new RuntimeException("Department name cannot be empty");
//        }
//        if(department.getCreateDate() == null){
//            throw new RuntimeException("Department create date cannot be empty");
//        }
//    }

    @Override
    @Transactional
    public void deleteDepartmentById(int id) {
        Optional<Department> existingDepartment = departmentRepository.findById(id);
        if (existingDepartment.isPresent()) {
            departmentRepository.deleteById(id);
        } else {
            throw ApplicationError.DEPARTMENT_NOT_FOUND;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse searchDepartmentsByName(String name) {
        return departmentMapper.toDepartmentResponse(departmentRepository.findByName(name));
    }


    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> searchDepartments(DepartmentFilter departmentFilter) {
        String name = departmentFilter.getName();
        Instant startDate = departmentFilter.getStartDate();
        Instant endDate = departmentFilter.getEndDate();

        Specification<Department> specs = Specification.where(null);
        if (name != null && !name.isBlank()) {
            specs = specs.and(DepartmentSpecification.findNameLike(name));
        }

        if(startDate != null && endDate != null){
            specs = specs.and(DepartmentSpecification.findStartDateAfter(startDate));
            specs = specs.and(DepartmentSpecification.findEndDateBefore(endDate));
        }else if(startDate != null){
            specs = specs.and(DepartmentSpecification.findStartDateAfter(startDate));
        }else if(endDate != null){
            specs = specs.and(DepartmentSpecification.findEndDateBefore(endDate));
        }

        return departmentMapper.toDepartmentResponseList(departmentRepository.findAll(specs).stream().toList());
    }
}
