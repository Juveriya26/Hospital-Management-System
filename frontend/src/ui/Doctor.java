package ui;

import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ui.model.DoctorModel;
import ui.model.database.DBConnection;
import ui.model.database.dao.DoctorDAO;

public class Doctor implements ActionListener {

    JFrame frame;

    JLabel title, idLabel, nameLabel, specializationLabel, phoneLabel;

    JTextField idField, nameField, specializationField, phoneField;

    JButton addBtn, updateBtn, deleteBtn, clearBtn, backBtn;

    JTable table;
    JScrollPane scroll;

    String data[][] = {};

    String column[] = {"Doctor ID","Doctor Name","Specialization","Phone"};
    DefaultTableModel model;

    public Doctor() {

        frame = new JFrame("Doctor Management");

        title = new JLabel("Doctor Management");
        title.setBounds(250,20,200,30);

        idLabel = new JLabel("Doctor ID");
        idLabel.setBounds(40,70,100,25);

        idField = new JTextField();
        idField.setBounds(150,70,180,25);

        nameLabel = new JLabel("Doctor Name");
        nameLabel.setBounds(40,110,100,25);

        nameField = new JTextField();
        nameField.setBounds(150,110,180,25);

        specializationLabel = new JLabel("Specialization");
        specializationLabel.setBounds(40,150,100,25);

        specializationField = new JTextField();
        specializationField.setBounds(150,150,180,25);

        phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(40,190,100,25);

        phoneField = new JTextField();
        phoneField.setBounds(150,190,180,25);

        addBtn = new JButton("Add");
        addBtn.setBounds(400,70,120,30);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(400,120,120,30);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(400,170,120,30);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(400,220,120,30);

        backBtn = new JButton("Back");
        backBtn.setBounds(400,270,120,30);

        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);
        idField.addActionListener(this);

        model = new DefaultTableModel(column,0);
        table = new JTable(model);
        scroll = new JScrollPane(table);
        scroll.setBounds(40,340,650,180);

        frame.add(title);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(specializationLabel);
        frame.add(specializationField);

        frame.add(phoneLabel);
        frame.add(phoneField);

        frame.add(addBtn);
        frame.add(updateBtn);
        frame.add(deleteBtn);
        frame.add(clearBtn);
        frame.add(backBtn);

        frame.add(scroll);

        frame.setSize(760,600);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loadDoctorTable();
        frame.setVisible(true);
    }
    public void loadDoctorTable() {

    model.setRowCount(0);

    DoctorDAO dao = new DoctorDAO();

    ArrayList<DoctorModel> list = dao.getDoctors();

    for (DoctorModel d : list) {

        Object row[] = {
            d.getDoctorId(),
            d.getName(),
            d.getSpecialization(),
            d.getPhone()
        };

        model.addRow(row);
    }
}

    @Override
    public void actionPerformed(ActionEvent e) {

       if(e.getSource()==addBtn){

    if(idField.getText().trim().isEmpty() ||
       nameField.getText().trim().isEmpty() ||
       specializationField.getText().trim().isEmpty() ||
       phoneField.getText().trim().isEmpty()){

        JOptionPane.showMessageDialog(frame,
                "Please fill all fields.");

        return;
    }
    if(phoneField.getText().length() != 10 ||
   !phoneField.getText().matches("\\d+")){

    JOptionPane.showMessageDialog(frame,
            "Phone number must contain exactly 10 digits.");

    return;
}
       try{

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO doctor VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, Integer.parseInt(idField.getText()));
        ps.setString(2, nameField.getText());
        ps.setString(3, specializationField.getText());
        ps.setString(4, phoneField.getText());

        ps.executeUpdate();
        loadDoctorTable();

        JOptionPane.showMessageDialog(frame,"Doctor Added Successfully");

        con.close();

    }catch(Exception ex){

        ex.printStackTrace();
        JOptionPane.showMessageDialog(frame,"Error : " + ex.getMessage());

    }

}
if(e.getSource()==idField){

    try{

        DoctorDAO dao = new DoctorDAO();

        DoctorModel d = dao.searchDoctor(
                Integer.parseInt(idField.getText()));

        if(d != null){

            nameField.setText(d.getName());
            specializationField.setText(d.getSpecialization());
            phoneField.setText(d.getPhone());

        }else{

            JOptionPane.showMessageDialog(frame,"Doctor Not Found");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(frame,"Invalid ID");

    }

}

       if(e.getSource()==updateBtn){

    try{

        DoctorModel d = new DoctorModel();

        d.setDoctorId(Integer.parseInt(idField.getText()));
        d.setName(nameField.getText());
        d.setSpecialization(specializationField.getText());
        d.setPhone(phoneField.getText());

        DoctorDAO dao = new DoctorDAO();

        if(dao.updateDoctor(d)){

            loadDoctorTable();

            JOptionPane.showMessageDialog(frame,
                    "Doctor Updated Successfully");

        }else{

            JOptionPane.showMessageDialog(frame,
                    "Doctor Not Found");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(frame,
                ex.getMessage());

    }

}

        if(e.getSource()==deleteBtn){

    try{

        DoctorDAO dao = new DoctorDAO();
        int confirm = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this doctor?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION);

if(confirm != JOptionPane.YES_OPTION){
    return;
}

        int id = Integer.parseInt(idField.getText());

        if(dao.deleteDoctor(id)){

            loadDoctorTable();

           
            JOptionPane.showMessageDialog(frame,
                    "Doctor Deleted Successfully");

        }else{

            JOptionPane.showMessageDialog(frame,
                    "Doctor Not Found");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(frame,
                ex.getMessage());

    }

}
        if(e.getSource()==clearBtn){

            idField.setText("");
            nameField.setText("");
            specializationField.setText("");
            phoneField.setText("");

        }

        if(e.getSource()==backBtn){

            frame.dispose();
            new Dashboard();

        }

    }

}