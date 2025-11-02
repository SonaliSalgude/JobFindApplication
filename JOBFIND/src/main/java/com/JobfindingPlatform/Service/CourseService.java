package com.JobfindingPlatform.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.JobfindingPlatform.DTO.CourseDTO;
import com.JobfindingPlatform.Entity.Course;
import com.JobfindingPlatform.Repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepo;

    // ✅ Add a new course
    public CourseDTO addCourse(CourseDTO dto) {
        Course course = new Course();
        course.setCourseTitle(dto.getCourseTitle());
        course.setCourseDescription(dto.getCourseDescription());
        course.setCourseCategory(dto.getCourseCategory());
        course.setAdminId(dto.getAdminId());
        course.setCreatedAt(LocalDateTime.now());
        course.setActive(true);

        courseRepo.save(course);

        dto.setId(course.getId());
        dto.setActive(course.isActive());
        return dto;
    }

    // ✅ Get all active courses
    public List<CourseDTO> getAllActiveCourses() {
        return courseRepo.findByActiveTrue().stream().map(c -> {
            CourseDTO dto = new CourseDTO();
            dto.setId(c.getId());
            dto.setCourseTitle(c.getCourseTitle());
            dto.setCourseDescription(c.getCourseDescription());
            dto.setCourseCategory(c.getCourseCategory());
            dto.setAdminId(c.getAdminId());
            dto.setActive(c.isActive());
            return dto;
        }).collect(Collectors.toList()); // ✅ Correct import and usage
    }

    // ✅ Deactivate a course
    public void deActiveCourse(Long id) {
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setActive(false);
        courseRepo.save(course);
    }
}
