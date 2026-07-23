package ui.model.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import ui.model.AppointmentModel;
import ui.model.database.DBConnection;

public class AppointmentDAO {

    // Add Appointment
    public boolean addAppointment(AppointmentModel a) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO appointment(appointment_id,patient_id,doctor_id,appointment_date,appointment_time) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getAppointmentId());
            ps.setInt(2, a.getPatientId());
            ps.setInt(3, a.getDoctorId());
            ps.setString(4, a.getAppointmentDate());
            ps.setString(5, a.getAppointmentTime());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // View Appointments
    public ArrayList<AppointmentModel> getAppointments() {

        ArrayList<AppointmentModel> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM appointment");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                AppointmentModel a = new AppointmentModel();

                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setPatientId(rs.getInt("patient_id"));
                a.setDoctorId(rs.getInt("doctor_id"));
                a.setAppointmentDate(rs.getString("appointment_date"));
                a.setAppointmentTime(rs.getString("appointment_time"));

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // Search Appointment
public AppointmentModel searchAppointment(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM appointment WHERE appointment_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            AppointmentModel a = new AppointmentModel();

            a.setAppointmentId(rs.getInt("appointment_id"));
            a.setPatientId(rs.getInt("patient_id"));
            a.setDoctorId(rs.getInt("doctor_id"));
            a.setAppointmentDate(rs.getString("appointment_date"));
            a.setAppointmentTime(rs.getString("appointment_time"));

            return a;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

// Update Appointment
public boolean updateAppointment(AppointmentModel a){

    try{

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE appointment SET patient_id=?, doctor_id=?, appointment_date=?, appointment_time=? WHERE appointment_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, a.getPatientId());
        ps.setInt(2, a.getDoctorId());
        ps.setString(3, a.getAppointmentDate());
        ps.setString(4, a.getAppointmentTime());
        ps.setInt(5, a.getAppointmentId());

        return ps.executeUpdate()>0;

    }catch(Exception e){
        e.printStackTrace();
        return false;
    }
}

// Delete Appointment
public boolean deleteAppointment(int id){

    try{

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM appointment WHERE appointment_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1,id);

        return ps.executeUpdate()>0;

    }catch(Exception e){
        e.printStackTrace();
        return false;
    }
}
}