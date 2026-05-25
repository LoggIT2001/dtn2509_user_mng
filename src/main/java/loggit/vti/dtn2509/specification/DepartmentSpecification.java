package loggit.vti.dtn2509.specification;

import loggit.vti.dtn2509.entity.Department;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.Instant;

public class DepartmentSpecification {
    public static Specification<Department> findNameLike(String name) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("name"), "%" + name + "%");
        });
    }

    public static Specification<Department> findStartDateAfter(Instant startDate) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.greaterThanOrEqualTo(root.get("createDate"), startDate);
        });
    }

    public static Specification<Department> findEndDateBefore(Instant endDate) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.lessThanOrEqualTo(root.get("createDate"), endDate);
        });
    }
}
