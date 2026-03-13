package com.wanted.crud;

import com.wanted.crud.course.controller.CourseController;
import com.wanted.crud.course.model.service.CourseService;
import com.wanted.crud.course.view.CourseInputView;
import com.wanted.crud.course.view.CourseOutputView;
import com.wanted.crud.global.config.JDBCTemplate;

import java.sql.Connection;
import java.sql.SQLException;

public class Application {
    public static void main(String[] args) {

        try (Connection con = JDBCTemplate.getConnection()) {
            System.out.println("✅데이터베이스 연결 성공");
            JDBCTemplate.printConnectionStatus();

            /*comment
            *  request 시 :
            *  Application이 실행이 되면 클라이언트가 입력할 수 있는 CourseInputView를 보여준다
            *  그 다음은 CourseController -> CourseService -> CourseDAO -> MySQL(RDBMS)
            *  response 시 위 과정이 역순
            *  디만 CourseOutputView를 통해 결과물을 보여줄 것이다 */

            /**
             * 문서화 주석
             * @deprecated : 아래에 작성된 코드는 나중에는 사라지는 코드
             * 객체 조입하기 */
            // 커넥션을 필요로 하는 DAO(데이터베이스에 접근)에게 con을 전달

            CourseService service = new CourseService(con);
            CourseController controller = new CourseController(service);
            CourseOutputView outputView = new CourseOutputView();
            CourseInputView inputView = new CourseInputView(outputView, controller);

            // Application 이 실랭되면 View 메서드를 호출
            inputView.displayMainMenu();

        } catch (SQLException e) {
            System.err.println("🚨데이터베이스 연결 실패");
        }finally{
            JDBCTemplate.close();
        }
    }
}
