package com.university.courseapi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.university.courseapi.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitle(String title);

}