package ui.model.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import ui.model.DoctorModel;
import ui.model.database.DBConnection;

public class DoctorDAO {

    // Add Doctor
    public boolean addDoctor(DoctorModel d) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO doctor(doctor_id,name,specialization,phone) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, d.getDoctorId());
            ps.setString(2, d.getName());
            ps.setString(3, d.getSpecialization());
            ps.setString(4, d.getPhone());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    // View Doctors
    public ArrayList<DoctorModel> getDoctors() {

        ArrayList<DoctorModel> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM doctor");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                DoctorModel d = new DoctorModel();

                d.setDoctorId(rs.getInt("doctor_id"));
                d.setName(rs.getString("name"));
                d.setSpecialization(rs.getString("specialization"));
                d.setPhone(rs.getString("phone"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // Search Doctor
public DoctorModel searchDoctor(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM doctor WHERE doctor_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            DoctorModel d = new DoctorModel();

            d.setDoctorId(rs.getInt("doctor_id"));
            d.setName(rs.getString("name"));
            d.setSpecialization(rs.getString("specialization"));
            d.setPhone(rs.getString("phone"));

            return d;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

// Update Doctor
public boolean updateDoctor(DoctorModel d) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE doctor SET name=?, specialization=?, phone=? WHERE doctor_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, d.getName());
        ps.setString(2, d.getSpecialization());
        ps.setString(3, d.getPhone());
        ps.setInt(4, d.getDoctorId());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

// Delete Doctor
public boolean deleteDoctor(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM doctor WHERE doctor_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}