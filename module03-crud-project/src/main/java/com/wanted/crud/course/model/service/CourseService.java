package com.wanted.crud.course.model.service;

import com.wanted.crud.course.model.dao.CourseDAO;
import com.wanted.crud.course.model.dao.CourseSectionDAO;
import com.wanted.crud.course.model.dto.CourseDTO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class CourseService {
    /*comment
    *  Service 계층의 역할
    *  - Service 게층은 비즈니스 로직을 담장하는 계층이다
    *  - 비즈니스 로직이란 ?
    *  - 단순히 sql 을 실행하는 것이 아닌 프로젝트(회사) 규칙 상 어떤 순서로 어떤 처리를 하는ㄴ가를 다루는 구문을 의미한다
    *  < Service 계층이 해야할 일 >
     *  1. DAO 호출
     *  2. 데이터 검증 및 가공
     *  3. 필요하면 여러 DAO를 조합 (예) 강의를 삽입할 때 강의가 가지고 있는 챕터 혹은 섹션 삽입)
     *  4. 트랜잭션 처리 (commit, rollback)
     *  5. 예외 처리
     *   < Service 계층이 하면 안 되는 일 >
     *  1. Scanner 입력처리
     *  2. 출력 처리
     *  3. SQL 작성
     *  4. commit, rollback 작업
     */

    private final CourseDAO courseDAO;
    private final CourseSectionDAO courseSectionDAO;
    private final Connection connection;

    public CourseService(Connection connection) {
        this.courseDAO = new CourseDAO(connection);
        this.courseSectionDAO = new CourseSectionDAO(connection);
        this.connection = connection;
    }

    public List<CourseDTO> findAllCourses(){
        try {
            return courseDAO.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("강의 전체 조최 중 에러 발생 🚨"+e);
        }
    }

}
