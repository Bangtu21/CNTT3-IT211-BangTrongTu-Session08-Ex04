package spring_boot.session08ex04.controller;

import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import spring_boot.session08ex04.service.LessonService;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/watch")
    public String watchLesson(
            @RequestHeader("X-User")
            String username,
            @RequestParam
            @Min(1)
            Long lessonId
    ) {
        return lessonService.learnLesson(lessonId, username);
    }
}
