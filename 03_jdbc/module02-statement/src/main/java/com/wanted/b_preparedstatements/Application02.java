package com.wanted.b_preparedstatements;

import java.sql.*;
import java.util.Scanner;

import static com.wanted.common.JDBCTemplate.getConnection;
import static com.wanted.common.JDBCTemplate.close;

public class Application02 {
    public static void main(String[] args) {

        Connection con = getConnection();
        PreparedStatement pstmt = null;
        ResultSet rset = null;


        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("조회하실 사번을 입력하세요 : ");
            String empId = sc.nextLine();

            // statement 는 Connection을 통해 객체 생성
            // pstmt = con.prepareStatement("select emp_id, emp_name from employee where emp_id = '"+empId+"'");
            pstmt = con.prepareStatement("select emp_id, emp_name from employee where emp_id = ?");
            /* ? : placeholder
            *  ?의 갯수에 따라 파라미터 인덱스가 결정된다
            *  ?는 항상 set 메서드를 통해 값을 채워줘야한다 */
            pstmt.setString(1,empId);

            rset = pstmt.executeQuery();

            if(rset.next()){
                /*comment
                 *  next() : ResultSet 을 목록화 시켜 행이 존재하면 True, 존재하지 않으면 False를 빈환 */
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
