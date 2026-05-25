package loggit.vti.dtn2509.repository;

import jakarta.transaction.Transactional;
import loggit.vti.dtn2509.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {
    Optional<User> findByUsername(String username);

    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String name, String lastName);

    @Query(value = "select * from users where first_name like :firstName and last_name like :lastName", nativeQuery = true)
    List<User> findByFirstNameAndLastNameQuery(String firstName, String lastName);

    @Query(value = "select u from User u where u.firstName like :firstName and u.lastName like :lastName")
    List<User> findByFirstNameAndLastNameHQL(String firstName, String lastName);

    List<User> findUserByDepartmentId(int departmentId);

    @Modifying
    @Transactional
    @Query(value = "update User u set u.firstName = :#{#user.firstName}, u.lastName = :#{#user.lastName}, u.role = :#{#user.role}, u.departmentId = :#{#user.departmentId} where u.id = :#{#user.id}")
    void updateUserTestHQL(@Param("user") User user);

    /// ////////////////////////////////////////////////
    List<User> findUserByFirstNameContainingIgnoreCase(String name); // select * from users where first_name like %?%
    List<User> findUserByLastNameContainingIgnoreCase(String lastName); // select * from users where last_name like %?%
    List<User> findUserByRole(String role); // select * from users where role = ?
    List<User> findUserByIdLessThanEqual(int id); // select * from users where id <= ?
    List<User> findUserByFirstNameContainingIgnoreCaseOrderByDepartmentId(String firstName); // select * from users where first_name like %?% order by department_id

}
