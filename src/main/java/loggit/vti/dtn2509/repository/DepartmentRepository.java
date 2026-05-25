package loggit.vti.dtn2509.repository;

import loggit.vti.dtn2509.entity.Department;
import loggit.vti.dtn2509.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


public interface DepartmentRepository extends JpaRepository<Department, Integer>, JpaSpecificationExecutor<Department> {
    Department findByName(String name);

    String name(String name);

    List<Department> findByCreateDate(LocalDate searchDate);

    @EntityGraph(attributePaths = {"users"})
    List<Department> findAll();


    /// /////////////////////////\
//    Department findById(int id); // select * from departments where id = ?
    List<Department> findDepartmentByCreateDateBefore(LocalDate searchDate); // select * from department where start_date < ?
    List<Department> findDepartmentByCreateDateAfter(LocalDate searchDate); // select * from department where start_date > ?
    List<Department> findDepartmentByCreateDateBetween(LocalDate searchDate, LocalDate searchDate2); // select * from department where start_date between ? and ?
    List<Department> findDepartmentByNameContainingIgnoreCase(String name); // select * from department where name like %?%
}
