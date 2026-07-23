package ui;

import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ui.model.AppointmentModel;
import ui.model.database.DBConnection;
import ui.model.database.dao.AppointmentDAO;

public class Appointment implements ActionListener {

    JFrame frame;

    JLabel title, idLabel, patientLabel, doctorLabel, dateLabel, timeLabel;

    JTextField idField, patientField, doctorField, dateField, timeField;

    JButton addBtn, updateBtn, deleteBtn, clearBtn, backBtn;
    JTable table;
JScrollPane scroll;

String column[] = {
    "Appointment ID",
    "Patient ID",
    "Doctor ID",
    "Date",
    "Time"
};

DefaultTableModel model;
 public Appointment() {

        frame = new JFrame("Appointment Management");

        title = new JLabel("Appointment Management");
        title.setBounds(180,20,250,30);

        idLabel = new JLabel("Appointment ID");
        idLabel.setBounds(50,70,120,25);

        idField = new JTextField();
        idField.setBounds(180,70,180,25);

        patientLabel = new JLabel("Patient ID");
        patientLabel.setBounds(50,110,120,25);

        patientField = new JTextField();
        patientField.setBounds(180,110,180,25);

        doctorLabel = new JLabel("Doctor ID");
        doctorLabel.setBounds(50,150,120,25);

        doctorField = new JTextField();
        doctorField.setBounds(180,150,180,25);

        dateLabel = new JLabel("Date");
        dateLabel.setBounds(50,190,120,25);

        dateField = new JTextField();
        dateField.setBounds(180,190,180,25);

        timeLabel = new JLabel("Time");
        timeLabel.setBounds(50,230,120,25);

        timeField = new JTextField();
        timeField.setBounds(180,230,180,25);

        addBtn = new JButton("Add");
        addBtn.setBounds(420,70,120,30);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(420,120,120,30);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(420,170,120,30);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(420,220,120,30);

        backBtn = new JButton("Back");
        backBtn.setBounds(420,270,120,30);

        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);
        idField.addActionListener(this);
        model = new DefaultTableModel(column,0);

        table = new JTable(model);

        scroll = new JScrollPane(table);

        scroll.setBounds(30,330,620,150);

        frame.add(scroll);

        frame.add(title);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(patientLabel);
        frame.add(patientField);

        frame.add(doctorLabel);
        frame.add(doctorField);

        frame.add(dateLabel);
        frame.add(dateField);

        frame.add(timeLabel);
        frame.add(timeField);

        frame.add(addBtn);
        frame.add(updateBtn);
        frame.add(deleteBtn);
        frame.add(clearBtn);
        frame.add(backBtn);

        frame.setSize(700,500);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loadAppointmentTable();
        frame.setVisible(true);
    }
    public void loadAppointmentTable() {

    model.setRowCount(0);

    AppointmentDAO dao = new AppointmentDAO();

    ArrayList<AppointmentModel> list = dao.getAppointments();

    for (AppointmentModel a : list) {

        Object row[] = {
            a.getAppointmentId(),
            a.getPatientId(),
            a.getDoctorId(),
            a.getAppointmentDate(),
            a.getAppointmentTime()
        };

        model.addRow(row);
    }
}
    @Override
    public void actionPerformed(ActionEvent e) {

       if(e.getSource()==addBtn){
        if(idField.getText().trim().isEmpty() ||
   patientField.getText().trim().isEmpty() ||
   doctorField.getText().trim().isEmpty() ||
   dateField.getText().trim().isEmpty() ||
   timeField.getText().trim().isEmpty()){

    JOptionPane.showMessageDialog(frame,
            "Please fill all fields.");

    return;
}

    try{

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO appointment VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, Integer.parseInt(idField.getText()));
        ps.setInt(2, Integer.parseInt(patientField.getText()));
        ps.setInt(3, Integer.parseInt(doctorField.getText()));
        ps.setString(4, dateField.getText());
        ps.setString(5, timeField.getText());

        ps.executeUpdate();
        loadAppointmentTable();

        JOptionPane.showMessageDialog(frame,"Appointment Added Successfully");

        con.close();

    }catch(Exception ex){

        ex.printStackTrace();
        JOptionPane.showMessageDialog(frame,"Error : " + ex.getMessage());

    }

}
if(e.getSource()==idField){

    try{

        AppointmentDAO dao = new AppointmentDAO();

        AppointmentModel a =
                dao.searchAppointment(
                Integer.parseInt(idField.getText()));

        if(a!=null){

            patientField.setText(
                    String.valueOf(a.getPatientId()));

            doctorField.setText(
                    String.valueOf(a.getDoctorId()));

            dateField.setText(
                    a.getAppointmentDate());

            timeField.setText(
                    a.getAppointmentTime());

        }else{

            JOptionPane.showMessageDialog(
                    frame,
                    "Appointment Not Found");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(
                frame,
                "Invalid Appointment ID");

    }

}

        else if(e.getSource()==updateBtn){

    AppointmentModel a = new AppointmentModel();

    a.setAppointmentId(Integer.parseInt(idField.getText()));
    a.setPatientId(Integer.parseInt(patientField.getText()));
    a.setDoctorId(Integer.parseInt(doctorField.getText()));
    a.setAppointmentDate(dateField.getText());
    a.setAppointmentTime(timeField.getText());

    AppointmentDAO dao = new AppointmentDAO();

    if(dao.updateAppointment(a)){

        loadAppointmentTable();

        JOptionPane.showMessageDialog(frame,
                "Appointment Updated Successfully");

    }else{

        JOptionPane.showMessageDialog(frame,
                "Update Failed");
    }
}

        else if(e.getSource()==deleteBtn){

    AppointmentDAO dao = new AppointmentDAO();
    int confirm = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this appointment?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION);

if(confirm != JOptionPane.YES_OPTION){
    return;
}

    if(dao.deleteAppointment(
            Integer.parseInt(idField.getText()))){

        loadAppointmentTable();

        JOptionPane.showMessageDialog(frame,
                "Appointment Deleted Successfully");

    }else{

        JOptionPane.showMessageDialog(frame,
                "Delete Failed");
    }
}

        else if(e.getSource()==clearBtn){
            idField.setText("");
            patientField.setText("");
            doctorField.setText("");
            dateField.setText("");
            timeField.setText("");
        }

        else if(e.getSource()==backBtn){
            frame.dispose();
            new Dashboard();
        }
    }
}