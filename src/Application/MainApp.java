package Application;

import db.DB;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MainApp {
    public static void main(String[] args) {

        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try{
            conn = DB.getConn();
            st = conn.createStatement();
            rs = st.executeQuery("select * from department");

            while (rs.next()){
                System.out.println(rs.getInt("Id") + ": " + rs.getString("Name"));
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            DB.closeResult(rs);
            DB.closeStatment(st);
            DB.closeConnection();
        }
    }
    }
