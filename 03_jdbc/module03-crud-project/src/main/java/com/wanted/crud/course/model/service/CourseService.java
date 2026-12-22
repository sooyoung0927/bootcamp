package com.wanted.crud.course.model.service;

import com.wanted.crud.course.model.dao.CourseDAO;
import com.wanted.crud.course.model.dao.CourseSectionDAO;
import com.wanted.crud.course.model.dto.CourseDTO;
import com.wanted.crud.course.model.dto.CourseSectionDTO;
import com.wanted.crud.course.model.dto.SectionDTO;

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

    public Long saveCourse(CourseDTO newCourse) {
        try {
            return courseDAO.save(newCourse);

        } catch (SQLException e) {
            throw new RuntimeException("강좌 등록 중 에러 발생 🚨");
        }
    }

//    public boolean findCourse(long id) {
//        return courseDAO.find(id);
//    }

    public int deleteCourse(long id) {
        try {
            return courseDAO.delete(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CourseDTO findById(long id) {
        try {
            return courseDAO.find(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CourseSectionDTO findCourseWithSections(long courseId){
        try {
            return courseDAO.findCourseWithSections(courseId);
        } catch (SQLException e) {
            throw new RuntimeException("강좌와 섹션 조인 중 에러 발생");
        }
    }

    public boolean createCourseWithDefaultSection(CourseDTO newCourse, SectionDTO newSection) {
        /*comment
        *  course 테이블에 강의를 insert
        *  course_section 테이블에 섹션 insert */

        try {
            /* setAutoCommit 을 끄는 이유는 2개의 작업 중 1개라도 오류가 나면
            *  우리가 직접 rollback을 시키기 위함
            *  또한 2개의 작업이 정상적으로 마무리 되면 직접 commit을 하기 위함  */
            connection.setAutoCommit(false);

            // 메서드란? 하나의 작업을 묶어둔 코드의 덩어리
            // 따라서 우리는 필요함에 있어 재호출을 통해 공통적인 작업을 효과적으로 수행할 수 있다

            // 이전에 만들어두었던 강의 등록 메서드 재활용
            // generatedCourseId = 강의 등록 시 생성된 PK값이 들어있다
            Long generatedCourseId = courseDAO.save(newCourse);

            if(generatedCourseId == null){
                throw new SQLException("🚨강좌 ID 생성에 실패했습니다 ");
            }
            // newSection 객체의 courseId는 null 값이다
            // 하지만 윗쪽에서 course를 등록하며 발생한 pk를 알았기 때문에
            // 해당 courseId 를 newSection 객체의 courseId 필드에 넣을 것이다.
            newSection.setCourse_id(generatedCourseId);

            // insert 가 성공적으로 수행되면 result 변수에 1이 담김
            int result = courseSectionDAO.save(newSection);

            if(result==0){
                throw new SQLException("😭섹션 생성 실패");
            }

            // 위 두 개의 논리적 작업이 잘 수행되면 commit()
            connection.commit();
            return true;

        } catch (SQLException e) {
            // try 구문에서 에러가 발생하면 catch 구문으로 넘어온다
            // 즉 우리는 try 구문 내에서 에러가 발생하면 catch 구문에서 connection을 롤백할 것이다
            try {
                connection.rollback();

            } catch (SQLException ex) {
                throw new RuntimeException("롤백 중 에러 발생"+ex);
            }
            return false;
        }finally{
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
