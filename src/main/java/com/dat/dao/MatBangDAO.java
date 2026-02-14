package dao;

import model.MatBang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatBangDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/tcomplex";
        String user = "root";
        String password = "123456"; // sửa đúng mật khẩu của mày

        return DriverManager.getConnection(url, user, password);
    }


    public List<MatBang> getAll() {
        List<MatBang> list = new ArrayList<>();
        String sql = "SELECT * FROM matbang";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MatBang mb = new MatBang();
                mb.setId(rs.getInt("id"));
                mb.setMaMatBang(rs.getString("ma_mat_bang"));
                mb.setTrangThai(rs.getString("trang_thai"));
                mb.setDienTich(rs.getDouble("dien_tich"));
                mb.setTang(rs.getInt("tang"));
                mb.setLoaiMatBang(rs.getString("loai_mat_bang"));
                mb.setGiaTien(rs.getDouble("gia_tien"));
                mb.setNgayBatDau(rs.getDate("ngay_bat_dau"));
                mb.setNgayKetThuc(rs.getDate("ngay_ket_thuc"));

                list.add(mb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
