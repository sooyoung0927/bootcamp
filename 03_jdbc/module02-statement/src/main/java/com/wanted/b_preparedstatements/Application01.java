package com.wanted.b_preparedstatements;

import java.sql.*;

import static com.wanted.common.JDBCTemplate.getConnection;
import static com.wanted.common.JDBCTemplate.close;

public class Application01 {
    public static void main(String[] args) {

        /*comment
        *  Statement는 sql 쿼리문을 실행할 때마다 sql 문이 dbms에 전송되어 sbms에서 sql 문을 번역하고
        *  컴파일을 하는 과정을 거치게 된다
        *  PreparedStatement는 최초에 한 번 실행될 때 sql문을 파싱하고 컴파일하는 것은 동일하지만
        *  동일한 구문을 여러 번 실행하면 최초에 컴파일 한 sql을 재사용하게 된다
        *  따라서 파싱하고 컴파일하는 과정을 생략하여 성능이 향상된다 */

        Connection con = getConnection();
        PreparedStatement pstmt = null;
        ResultSet rset = null;

        try {
            // statement 는 Connection을 통해 객체 생성
            pstmt = con.prepareStatement("select emp_id, emp_name from employee");

            rset = pstmt.executeQuery();

            while(rset.next()){
                System.out.println( rset.getString("emp_id")+"번, "+
                        rset.getString("emp_name")+"사원" );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally{
            close(pstmt);
            close(con);
            close(rset);
        }

    }
}
