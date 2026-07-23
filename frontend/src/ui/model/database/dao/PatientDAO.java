package ui.model.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import ui.model.PatientModel;
import ui.model.database.DBConnection;

public class PatientDAO {

    // Add Patient
    public boolean addPatient(PatientModel p) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patient(patient_id,name,age,gender,phone) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getGender());
            ps.setString(5, p.getPhone());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // View Patients
    public ArrayList<PatientModel> getPatients() {

        ArrayList<PatientModel> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM patient");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                PatientModel p = new PatientModel();

                p.setPatientId(rs.getInt("patient_id"));
                p.setName(rs.getString("name"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setPhone(rs.getString("phone"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // Search Patient
public PatientModel searchPatient(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM patient WHERE patient_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            PatientModel p = new PatientModel();

            p.setPatientId(rs.getInt("patient_id"));
            p.setName(rs.getString("name"));
            p.setAge(rs.getInt("age"));
            p.setGender(rs.getString("gender"));
            p.setPhone(rs.getString("phone"));

            return p;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

// Update Patient
public boolean updatePatient(PatientModel p) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE patient SET name=?, age=?, gender=?, phone=? WHERE patient_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getName());
        ps.setInt(2, p.getAge());
        ps.setString(3, p.getGender());
        ps.setString(4, p.getPhone());
        ps.setInt(5, p.getPatientId());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

// Delete Patient
public boolean deletePatient(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM patient WHERE patient_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}