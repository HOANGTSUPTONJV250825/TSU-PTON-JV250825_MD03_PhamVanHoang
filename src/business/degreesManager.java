package business;

import entity.degree;
import untill.ConnentionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class degreesManager {
    public static List<degree> FindAll(){
        Connection conn = null;
        CallableStatement stmt = null;
        List<degree> degrees = new ArrayList<>();
        try {
            conn = ConnentionDB.getConnection();
            stmt = conn.prepareCall("{call FindAll()}");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                degree degree = new degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getDate("degree_date"));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
                degrees.add(degree);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnentionDB.closeConnection(conn);
        }
        return degrees;
    }

    public static boolean AddDegrees(degree degree){
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnentionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call AddDegree(?,?,?,?,?,?)}");
            stmt.setString(1, degree.getDegree_name());
            stmt.setString(2, degree.getEmp_id());
            stmt.setDate(3, new Date(degree.getDegree_date().getTime()));
            stmt.setString(4,degree.getSchool_name());
            stmt.setInt(5,degree.getDegree_year());
            stmt.setString(6,degree.getDegree_classification());
            stmt.executeUpdate();
            conn.commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnentionDB.closeConnection(conn);
        }
        return false;
    }

    public static List<degree> FindInforDegree(String inEmpID){
        Connection conn = null;
        CallableStatement stmt = null;
        List<degree> degrees = new ArrayList<>();
        try {
            conn = ConnentionDB.getConnection();
            stmt = conn.prepareCall("{call FindInforByemp_id(?)}");
            stmt.setString(1,inEmpID);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                degree degree = new degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getDate("degree_date"));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
                degrees.add(degree);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnentionDB.closeConnection(conn);
        }
        return degrees;
    }

    public static boolean UpdateInfor(degree degree){
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnentionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call UpdateInfor(?,?,?,?,?,?,?)}");
            stmt.setInt(1,degree.getDegree_id());
            stmt.setString(2, degree.getDegree_name());
            stmt.setString(3, degree.getEmp_id());
            stmt.setDate(4, new Date(degree.getDegree_date().getTime()));
            stmt.setString(5,degree.getSchool_name());
            stmt.setInt(6,degree.getDegree_year());
            stmt.setString(7,degree.getDegree_classification());
            stmt.executeUpdate();
            conn.commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnentionDB.closeConnection(conn);
        }
        return false;
    }

    public static boolean DeleteInfor(int inDegreeID){
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnentionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call DeleteInfor(?)}");
            stmt.setInt(1,inDegreeID);
            stmt.executeUpdate();
            conn.commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnentionDB.closeConnection(conn);
        }
        return false;
    }

    public static List<degree> findInforByName(String inName){
        Connection conn = null;
        CallableStatement stmt = null;
        List<degree> degrees = new ArrayList<>();
        try {
            conn = ConnentionDB.getConnection();
            stmt = conn.prepareCall("{call FindInforByName(?)}");
            stmt.setString(1,inName);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                degree degree = new degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getDate("degree_date"));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
                degrees.add(degree);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnentionDB.closeConnection(conn);
        }
        return degrees;
    }
}
