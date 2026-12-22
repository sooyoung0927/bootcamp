package com.wanted.a_statements;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import static com.wanted.common.JDBCTemplate.getConnection;
import static com.wanted.common.JDBCTemplate.close;

public class Application02 {
    public static void main(String[] args) {

        /*comment
         *  JDBC 에 핵심적인 인터페이스 두 가지
         *  1. Statement
         *  - sql 문을 저장하고 실행할 수 있는 기능을 가진 인터페이스
         *  2. ResultSet
         *  - sql 문 결과 집합을 받아올 수 있는 인터페이스
         * */

        Connection con = getConnection();
        Statement stmt = null;
        ResultSet rset = null;


        try {
            // statement 는 Connection을 통해 객체 생성
            stmt = con.createStatement();

            Scanner sc = new Scanner(System.in);
            System.out.print("조회하실 사번을 입력하세요 : ");
            String empId = sc.nextLine();

            rset = stmt.executeQuery("select emp_id, emp_name from employee where emp_id = '"+empId+"'");

            if(rset.next()){
                /*comment
                 *  next() : ResultSet 을 목록화 시켜 행이 존재하면 True, 존재하지 않으면 False를 빈환 */
                System.out.println( rset.getString("emp_id")+"번, "+
                        rset.getString("emp_name")+"사원" );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally{
            close(stmt);
            close(con);
            close(rset);
        }

    }
}
