package dao;

import db.DBConn;

import java.sql.*;

public class Dao {

    public double getBalance(Connection conn, String id){
        String sql="SELECT balance FROM account WHERE id=?";
        try (PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return rs.getDouble("balance");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }
    public void sendCash(String fromId,String toId, double amount) throws SQLException {
        Connection conn=null;
        try {
            conn= DBConn.getConnection();
            conn.setAutoCommit(false);
            double balance=getBalance(conn,fromId);
            if (balance<=amount){
                throw new RuntimeException("Khong du tien hoac id nguoi gui khong ton tai");
            }
            try (CallableStatement){
                conn.commit();
            }
        } catch (Exception e) {
            if(conn!=null) conn.rollback();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
