package com.wanted.crud.course.model.dto;

public class SectionDTO {

    private Long section_id;
    private Long course_id;
    private String title;
    private int sectionOrder;

    public SectionDTO() {
    }

    public SectionDTO(Long section_id, Long course_id, String title, int sectionOrder) {
        this.section_id = section_id;
        this.course_id = course_id;
        this.title = title;
        this.sectionOrder = sectionOrder;
    }

    public long getSection_id() {
        return section_id;
    }

    public void setSection_id(long section_id) {
        this.section_id = section_id;
    }

    public long getCourse_id() {
        return course_id;
    }

    public void setCourse_id(long course_id) {
        this.course_id = course_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getSectionOrder() {
        return sectionOrder;
    }

    public void setSectionOrder(int sectionOrder) {
        this.sectionOrder = sectionOrder;
    }

    @Override
    public String toString() {
        return "SectionDTO{" +
                "section_id=" + section_id +
                ", course_id=" + course_id +
                ", title='" + title + '\'' +
                ", sectionOrder=" + sectionOrder +
                '}';
    }
}
