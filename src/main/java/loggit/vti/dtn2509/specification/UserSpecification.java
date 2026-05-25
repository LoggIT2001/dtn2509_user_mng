package loggit.vti.dtn2509.specification;

import loggit.vti.dtn2509.entity.User;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

public class UserSpecification {
    public static Specification<User> findUserNameLike(String username) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("username"), "%" + username + "%");
        });
    }
    public static Specification<User> findFirstNameLike(String firstName) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("firstName"), "%" + firstName + "%");
        });
    }
    public static Specification<User> findLastNameLike(String lastName) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("lastName"), "%" + lastName + "%");
        });
    }
    public static Specification<User> findRoleLike(String role) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("role"), "%" + role + "%");
        });
    }
}
