package ui;

import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ui.model.PatientModel;
import ui.model.database.DBConnection;
import ui.model.database.dao.PatientDAO;

public class Patient implements ActionListener {

    JFrame frame;

    JLabel title, idLabel, nameLabel, ageLabel, genderLabel, phoneLabel;

    JTextField idField, nameField, ageField, phoneField;

    JRadioButton male, female;
    ButtonGroup group;

    JButton addBtn, updateBtn, deleteBtn, clearBtn, backBtn;

    JTable table;
    JScrollPane scroll;

    String data[][] = {};

    String column[] = {"ID","Name","Age","Gender","Phone"};
    DefaultTableModel model;

    public Patient(){

        frame = new JFrame("Patient Management");

        title = new JLabel("Patient Management");
        title.setBounds(250,20,200,30);

        idLabel = new JLabel("Patient ID");
        idLabel.setBounds(40,70,100,25);

        idField = new JTextField();
        idField.setBounds(150,70,150,25);

        nameLabel = new JLabel("Name");
        nameLabel.setBounds(40,110,100,25);

        nameField = new JTextField();
        nameField.setBounds(150,110,150,25);

        ageLabel = new JLabel("Age");
        ageLabel.setBounds(40,150,100,25);

        ageField = new JTextField();
        ageField.setBounds(150,150,150,25);

        genderLabel = new JLabel("Gender");
        genderLabel.setBounds(40,190,100,25);

        male = new JRadioButton("Male");
        male.setBounds(150,190,70,25);

        female = new JRadioButton("Female");
        female.setBounds(230,190,80,25);

        group = new ButtonGroup();
        group.add(male);
        group.add(female);

        phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(40,230,100,25);

        phoneField = new JTextField();
        phoneField.setBounds(150,230,150,25);

        addBtn = new JButton("Add");
        addBtn.setBounds(380,70,120,30);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(380,120,120,30);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(380,170,120,30);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(380,220,120,30);

        backBtn = new JButton("Back");
        backBtn.setBounds(380,270,120,30);

        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);
        idField.addActionListener(this);

        model = new DefaultTableModel(column, 0);
        table = new JTable(model);
        scroll = new JScrollPane(table);
        scroll.setBounds(30,330,550,180);

        frame.add(title);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(ageLabel);
        frame.add(ageField);

        frame.add(genderLabel);
        frame.add(male);
        frame.add(female);

        frame.add(phoneLabel);
        frame.add(phoneField);

        frame.add(addBtn);
        frame.add(updateBtn);
        frame.add(deleteBtn);
        frame.add(clearBtn);
        frame.add(backBtn);

        frame.add(scroll);

        frame.setSize(650,600);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        loadPatientTable();

        frame.setVisible(true);


    }
    public void loadPatientTable() {

    model.setRowCount(0);

    PatientDAO dao = new PatientDAO();

    ArrayList<PatientModel> list = dao.getPatients();

    for (PatientModel p : list) {

        Object row[] = {
            p.getPatientId(),
            p.getName(),
            p.getAge(),
            p.getGender(),
            p.getPhone()
        };

        model.addRow(row);
    }
}

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==addBtn){
            if(idField.getText().trim().isEmpty() ||
   nameField.getText().trim().isEmpty() ||
   ageField.getText().trim().isEmpty() ||
   phoneField.getText().trim().isEmpty() ||
   (!male.isSelected() && !female.isSelected())){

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

                String gender = "";

                if(male.isSelected()){
                    gender = "Male";
                }else if(female.isSelected()){
                    gender = "Female";
                }

                String sql = "INSERT INTO patient VALUES(?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(idField.getText()));
                ps.setString(2, nameField.getText());
                ps.setInt(3, Integer.parseInt(ageField.getText()));
                ps.setString(4, gender);
                ps.setString(5, phoneField.getText());

               ps.executeUpdate();

               loadPatientTable();

               JOptionPane.showMessageDialog(frame,"Patient Added Successfully");

               con.close();

            }catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame,"Error : " + ex.getMessage());
            }
        }
        if(e.getSource()==idField){

    try{

        PatientDAO dao = new PatientDAO();

        PatientModel p = dao.searchPatient(
                Integer.parseInt(idField.getText()));

        if(p != null){

            nameField.setText(p.getName());
            ageField.setText(String.valueOf(p.getAge()));
            phoneField.setText(p.getPhone());

            if(p.getGender().equals("Male")){
                male.setSelected(true);
            }else{
                female.setSelected(true);
            }

        }else{

            JOptionPane.showMessageDialog(frame,"Patient Not Found");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(frame,"Invalid ID");

    }

}

       if(e.getSource()==updateBtn){

    try{

        String gender = "";

        if(male.isSelected()){
            gender = "Male";
        }else{
            gender = "Female";
        }

        PatientModel p = new PatientModel();

        p.setPatientId(Integer.parseInt(idField.getText()));
        p.setName(nameField.getText());
        p.setAge(Integer.parseInt(ageField.getText()));
        p.setGender(gender);
        p.setPhone(phoneField.getText());

        PatientDAO dao = new PatientDAO();

        if(dao.updatePatient(p)){

            loadPatientTable();

            JOptionPane.showMessageDialog(frame,
                    "Patient Updated Successfully");

        }else{

            JOptionPane.showMessageDialog(frame,
                    "Update Failed");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(frame,
                ex.getMessage());

    }

}

        if(e.getSource()==deleteBtn){

    try{

        PatientDAO dao = new PatientDAO();
        int confirm = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this patient?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION);

if(confirm != JOptionPane.YES_OPTION){
    return;
}

        int id = Integer.parseInt(idField.getText());

        if(dao.deletePatient(id)){

            loadPatientTable();

            JOptionPane.showMessageDialog(frame,
                    "Patient Deleted Successfully");

        }else{

            JOptionPane.showMessageDialog(frame,
                    "Patient Not Found");

        }

    }catch(Exception ex){

        JOptionPane.showMessageDialog(frame,
                ex.getMessage());

    }

}

        if(e.getSource()==clearBtn){

            idField.setText("");
            nameField.setText("");
            ageField.setText("");
            phoneField.setText("");
            group.clearSelection();

        }

        if(e.getSource()==backBtn){

            frame.dispose();
            new Dashboard();

        }
    }
}