package com.wanted.a_statements;

import com.wanted.common.EmployeeDTO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static com.wanted.common.JDBCTemplate.getConnection;
import static com.wanted.common.JDBCTemplate.close;

public class Application04 {
    /*comment
    *  select * from employee;
    *  Application03에서는 EmployeeDTO 에 1 명을 담았다
    *  그렇다면 모든 회원은 어떻게 담을까
    *  */
    public static void main(String[] args) {

        Connection con = getConnection();
        Statement stmt = null;
        ResultSet rset = null;

        // 1명의 모든 정보를 담을 수 있는 EmployeeDTO 객체 생성
        EmployeeDTO emp = null;


        try {
            // statement 는 Connection을 통해 객체 생성
            stmt = con.createStatement();

            rset = stmt.executeQuery("select * from employee ");

            while(rset.next()){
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
                System.out.println(emp);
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
