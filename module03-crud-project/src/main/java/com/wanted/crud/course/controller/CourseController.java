package com.wanted.crud.course.controller;

import com.wanted.crud.course.model.dto.CourseDTO;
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
}
