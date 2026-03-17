package com.wanted.crud.course.controller;

import com.wanted.crud.course.model.dto.CourseDTO;
import com.wanted.crud.course.model.dto.CourseSectionDTO;
import com.wanted.crud.course.model.dto.SectionDTO;
import com.wanted.crud.course.model.service.CourseService;

import java.util.List;

public class CourseController {
    // 사용자의 입력으로 명령이 도착했을 때 뭘 할지 알려주는 역할
    /*comment
    *  Controller 계층의 책임
    *  - Controller는 View와 Service 사이를 연결하는 커멘드 센터이다
    *  - View 가 사용자에게 입력을 받고 그  입력을 Controller에게 전달하면 Controller는 적절한 Service 계층 메서드를 호출한다
    *   < Controller가 해야할 일 >
    *  1. View에서 받은 요청을 처리하는 메서드
    *  2. Service 메서드 호출하는 코드
    *  3. 필요하면 DTO/객체를 조립하는 코드
    *   < Controller가 하면 안 되는 일 >
    *  1. Scanner 입력처리
    *  2. 출력 처리
    *  3. SQL 작성
    *  4. commit, rollback 작업
     */


    private final CourseService service;

    public CourseController(CourseService service){
        this.service = service;
    }


    public boolean updateCourse(long id, String title, String description) {
        return true;
    }

    public List<CourseDTO> findAllCourses() {
        return service.findAllCourses();
    }

    /**
     * 사용자가 입력한 데이터를 바탕으로 강좌를 삽입한다
     * @param title 사용자가 입력한 강좌의 제목
     * @param description 사용자가 입력한 강좌의 설명 */
    public Long createCourse(String title, String description) {
        /*comment
        *  title과 description은 논리적으로 묶여야하는 데이터이다
        *  author_id(작성자명)은 나중에 로그인 한 유저 객체에서 추출해서 넣어줘야한다 */
        CourseDTO newCourse = new CourseDTO(null,1L,title,description,"draft");
        return service.saveCourse(newCourse);
    }

    public boolean deleteCourseById(long id) {
        // 문자열로 가장 쉽게 바꾸는 방법
        // + " "
        // 문자를 숫자로 바꾸는 방법
        // + 0
        return service.deleteCourse(id)>0;
    }

    public CourseDTO findCourseById(long id) {
        return service.findById(id);
    }

   public CourseSectionDTO findJoin(long courseId){
        return service.findCourseWithSections(courseId);
   }

   /**
    * 트랜잭션 테스트 전용 메서드
    * 강의와 섹션 동시에 삽입 */
    public boolean createCourseWithDefaultSection() {
        // 강의 객체
        CourseDTO newCourse = new CourseDTO(null, 1L, "JAVA transaction master",
                                            "트랜잭션을 활용헌 겅의 등록", "draft");
        SectionDTO newSection = new SectionDTO(null,null,"chapter01.트랜잭션 이해하기",1);

        return service.createCourseWithDefaultSection(newCourse,newSection);
    }
}
