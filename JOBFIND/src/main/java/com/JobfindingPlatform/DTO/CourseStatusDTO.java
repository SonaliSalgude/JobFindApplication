package com.JobfindingPlatform.DTO;

public class CourseStatusDTO {
    private int totalCourse;
    private int activeCourse;
    private int inactiveCourse;

    public CourseStatusDTO() {
    }

    public CourseStatusDTO(int totalCourse, int activeCourse, int inactiveCourse) {
        this.totalCourse = totalCourse;
        this.activeCourse = activeCourse;
        this.inactiveCourse = inactiveCourse;
    }

    public int getTotalCourse() {
        return totalCourse;
    }

    public void setTotalCourse(int totalCourse) {
        this.totalCourse = totalCourse;
    }

    public int getActiveCourse() {
        return activeCourse;
    }

    public void setActiveCourse(int activeCourse) {
        this.activeCourse = activeCourse;
    }

    public int getInactiveCourse() {
        return inactiveCourse;
    }

    public void setInactiveCourse(int inactiveCourse) {
        this.inactiveCourse = inactiveCourse;
    }
}
