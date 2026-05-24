package spring_boot.session08ex04.service.impl;

import org.springframework.stereotype.Service;
import spring_boot.session08ex04.exeption.AccessDeniedException;
import spring_boot.session08ex04.exeption.ResourceNotFoundException;
import spring_boot.session08ex04.model.entity.LessonVideo;
import spring_boot.session08ex04.repository.LessonVideoRepository;
import spring_boot.session08ex04.service.LessonService;

@Service
public class LessonServiceImpl implements LessonService {
    private final LessonVideoRepository lessonVideoRepository;

    public LessonServiceImpl(LessonVideoRepository lessonVideoRepository) {
        this.lessonVideoRepository = lessonVideoRepository;
    }

    @Override
    public String learnLesson(Long lessonId, String username) {
        LessonVideo lesson = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy video lesson"));

        //Test user chưa mua khóa học
        boolean purchased = false;

        if (!lesson.getIsFree() && !purchased) {
            throw new AccessDeniedException("Bạn chưa mua khóa học này");
        }

        return lesson.getVideoUrl();
    }
}
