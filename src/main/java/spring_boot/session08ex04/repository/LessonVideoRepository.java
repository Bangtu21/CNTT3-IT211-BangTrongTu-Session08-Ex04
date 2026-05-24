package spring_boot.session08ex04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session08ex04.model.entity.LessonVideo;

public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}
