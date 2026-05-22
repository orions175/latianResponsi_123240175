/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanresponsi.model.recruit;

import latihanresponsi.model.recruit.ModelRecruit;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import latihanresponsi.model.ConnectorDB;
/**
 * Semua Querry berasal dari file ini pokoknya 
 * @author Orions29
 */
public class DAORecruit implements InterfaceDAORecruit{
//    Tempat bikin koneksi 
    private Connection connection;

    public DAORecruit() {
//        otomatis bikin koneksi terus dikasi ke atribut
        this.connection = ConnectorDB.getConnection();
    }
/**
 * start insert ke database pake statement, nanti ini plek ketiplek sama yang update beda dikit
 * @param m 
 */
    @Override
    public void insert(ModelRecruit m) {
        PreparedStatement statement = null;
        String sql = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES (?, ?, ?, ?, ?, ?, ?);";
        try {
            statement = connection.prepareStatement(sql);
            statement.setString(1, m.getNama());
            statement.setString(2, m.getPath());
            statement.setInt(3, m.getWriting());
            statement.setInt(4, m.getCoding());
            statement.setInt(5, m.getInterview());
            statement.setFloat(6, m.getScore());
            statement.setString(7, m.getStatus());
            statement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Gagal Insert: " + ex.getMessage());
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException ex) {
            }
        }
    }

    @Override
    public void update(ModelRecruit m) {
        PreparedStatement statement = null;
        String sql = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, interview=?, score=?, status=? WHERE id=?;";
        try {
            statement = connection.prepareStatement(sql);
            statement.setString(1, m.getNama());
            statement.setString(2, m.getPath());
            statement.setInt(3, m.getWriting());
            statement.setInt(4, m.getCoding());
            statement.setInt(5, m.getInterview());
            statement.setFloat(6, m.getScore());
            statement.setString(7, m.getStatus());
            statement.setInt(8, m.getId());
            statement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Gagal Update: " + ex.getMessage());
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException ex) {
            }
        }
    }
    
/**
 * Ngedelete user di id tertentu nyarinya lewat database
 * @param id 
 */
    @Override
    public void delete(int id) {
        PreparedStatement statement = null;
        String sql = "DELETE FROM recruit WHERE id=?;";
        try {
            statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Gagal Delete: " + ex.getMessage());
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException ex) {
            }
        }
    }
/**
 * Ngambil seluruh data recruit 
 * @return dikembaliin dalam bentuk list 
 */
    @Override
    public List<ModelRecruit> getAll() {
        List<ModelRecruit> list = new ArrayList<>();
        Statement st = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM recruit;";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                ModelRecruit m = new ModelRecruit();
                m.setId(rs.getInt("id"));
                m.setNama(rs.getString("nama"));
                m.setPath(rs.getString("path"));
                m.setWriting(rs.getInt("writing"));
                m.setCoding(rs.getInt("coding"));
                m.setInterview(rs.getInt("interview"));
                m.setScore(rs.getFloat("score"));
                m.setStatus(rs.getString("status"));
                list.add(m);
            }
        } catch (SQLException ex) {
            System.out.println("Gagal Ambil Data: " + ex.getMessage());
        } finally {
//            Nutup Statement apapun yang terjadi
            try {
                if (rs != null) {
                    rs.close();
                }
                if (st != null) {
                    st.close();
                }
            } catch (SQLException ex) {
            }
        }
        return list;
    }
}
