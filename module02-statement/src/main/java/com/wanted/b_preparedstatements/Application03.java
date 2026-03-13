package com.wanted.b_preparedstatements;

import com.wanted.common.EmployeeDTO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.InvalidPropertiesFormatException;
import java.util.Properties;
import java.util.Scanner;

import static com.wanted.common.JDBCTemplate.getConnection;
import static com.wanted.common.JDBCTemplate.close;

public class Application03 {
    public static void main(String[] args) {

        /*comment
         *  sql 문은 한 줄로 끝나면 물자열로 작성해도 큰 무리가 없다
         *  다만 조인을 하거나 조건이 복잡해진다면 문자열 합치기로 sql구문을 작성하기 어려워진다
         * */

        Connection con = getConnection();
        PreparedStatement pstmt = null;
        ResultSet rset = null;

        // 1명의 모든 정보를 담을 수 있는 EmployeeDTO 객체 생성
        EmployeeDTO emp = null;

        Properties prop = new Properties();

        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("조회하실 사번을 입력하세요 : ");
            String empId = sc.nextLine();


            prop.loadFromXML(
                    new FileInputStream("src/main/java/com/wanted/b_preparedstatements/employee-query.xml"));

            String query = prop.getProperty("selectEmpById");

            // statement 는 Connection을 통해 객체 생성
            pstmt = con.prepareStatement(query);
            pstmt.setString(1,empId);

            rset = pstmt.executeQuery();

            if(rset.next()){
                emp = new EmployeeDTO();
                emp.setEmpId(rset.getString("EMP_ID"));
                emp.setEmpName(rset.getString("EMP_NAME"));
                emp.setEmpNo(rset.getString("EMP_NO"));
                emp.setEmail(rset.getString("EMAIL"));
                emp.setPhone(rset.getString("PHONE"));
                emp.setDeptCode(rset.getString("DEPT_CODE"));
                emp.setJobCode(rset.getString("JOB_CODE"));
                emp.setSalLevel(rset.getString("SAL_LEVEL"));
                emp.setSalary(rset.getInt("SALARY"));
                emp.setBonus(rset.getDouble("BONUS"));
                emp.setManagerId(rset.getString("MANAGER_ID"));
                emp.setHireDate(rset.getDate("HIRE_DATE"));
                emp.setEntDate(rset.getDate("ENT_DATE"));
                emp.setEntYn(rset.getString("ENT_YN"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (InvalidPropertiesFormatException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally{
            close(pstmt);
            close(con);
            close(rset);
        }

        System.out.println("조회한 사원의 정보 : "+emp);

    }
}
