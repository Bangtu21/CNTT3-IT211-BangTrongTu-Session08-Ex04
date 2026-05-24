package spring_boot.session08ex04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session08ex04.model.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
