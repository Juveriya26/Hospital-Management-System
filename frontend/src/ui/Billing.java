package ui;

import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ui.model.BillingModel;
import ui.model.database.DBConnection;
import ui.model.database.dao.BillingDAO;

public class Billing implements ActionListener {

    JFrame frame;

    JLabel title, billIdLabel, patientIdLabel, amountLabel, paymentLabel, dateLabel;

    JTextField billIdField, patientIdField, amountField, dateField;

    JComboBox<String> paymentBox;

    JButton addBtn, updateBtn, deleteBtn, clearBtn, backBtn;

    JTable table;
    JScrollPane scroll;

    String column[] = {
        "Bill ID",
        "Patient ID",
        "Amount",
        "Payment",
        "Date"
    };

    DefaultTableModel model;

    public Billing() {

        frame = new JFrame("Billing Management");

        title = new JLabel("Billing Management");
        title.setBounds(220,20,200,30);

        billIdLabel = new JLabel("Bill ID");
        billIdLabel.setBounds(50,70,120,25);

        billIdField = new JTextField();
        billIdField.setBounds(180,70,180,25);

        patientIdLabel = new JLabel("Patient ID");
        patientIdLabel.setBounds(50,110,120,25);

        patientIdField = new JTextField();
        patientIdField.setBounds(180,110,180,25);

        amountLabel = new JLabel("Amount");
        amountLabel.setBounds(50,150,120,25);

        amountField = new JTextField();
        amountField.setBounds(180,150,180,25);

        paymentLabel = new JLabel("Payment Method");
        paymentLabel.setBounds(50,190,120,25);

        String methods[] = {"Cash","Card","UPI"};

        paymentBox = new JComboBox<>(methods);
        paymentBox.setBounds(180,190,180,25);

        dateLabel = new JLabel("Bill Date");
        dateLabel.setBounds(50,230,120,25);

        dateField = new JTextField();
        dateField.setBounds(180,230,180,25);

        addBtn = new JButton("Add");
        addBtn.setBounds(430,70,120,30);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(430,120,120,30);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(430,170,120,30);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(430,220,120,30);

        backBtn = new JButton("Back");
        backBtn.setBounds(430,270,120,30);

        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);
        billIdField.addActionListener(this);

        model = new DefaultTableModel(column,0);
        table = new JTable(model);
        scroll = new JScrollPane(table);
        scroll.setBounds(30,330,620,150);

        frame.add(title);
        frame.add(billIdLabel);
        frame.add(billIdField);
        frame.add(patientIdLabel);
        frame.add(patientIdField);
        frame.add(amountLabel);
        frame.add(amountField);
        frame.add(paymentLabel);
        frame.add(paymentBox);
        frame.add(dateLabel);
        frame.add(dateField);
        frame.add(addBtn);
        frame.add(updateBtn);
        frame.add(deleteBtn);
        frame.add(clearBtn);
        frame.add(backBtn);
        frame.add(scroll);

        frame.setSize(700,550);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        loadBillTable();

        frame.setVisible(true);
    }

    public void loadBillTable(){

        model.setRowCount(0);

        BillingDAO dao = new BillingDAO();

        ArrayList<BillingModel> list = dao.getBills();

        for(BillingModel b : list){

            Object row[] = {
                b.getBillId(),
                b.getPatientId(),
                b.getAmount(),
                b.getPaymentMethod(),
                b.getBillDate()
            };

            model.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==addBtn){
        if(billIdField.getText().trim().isEmpty() ||
   patientIdField.getText().trim().isEmpty() ||
   amountField.getText().trim().isEmpty() ||
   dateField.getText().trim().isEmpty()){

    JOptionPane.showMessageDialog(frame,
            "Please fill all fields.");

    return;
}

            try{

                Connection con = DBConnection.getConnection();

                String sql = "INSERT INTO billing VALUES(?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1,Integer.parseInt(billIdField.getText()));
                ps.setInt(2,Integer.parseInt(patientIdField.getText()));
                ps.setDouble(3,Double.parseDouble(amountField.getText()));
                ps.setString(4,paymentBox.getSelectedItem().toString());
                ps.setString(5,dateField.getText());

                ps.executeUpdate();

                loadBillTable();

                JOptionPane.showMessageDialog(frame,"Bill Added Successfully");

                con.close();

            }catch(Exception ex){

                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame,"Error : "+ex.getMessage());

            }

        }

        if(e.getSource()==billIdField){

            try{

                BillingDAO dao = new BillingDAO();

                BillingModel b = dao.searchBill(
                        Integer.parseInt(billIdField.getText()));

                if(b!=null){

                    patientIdField.setText(String.valueOf(b.getPatientId()));
                    amountField.setText(String.valueOf(b.getAmount()));
                    paymentBox.setSelectedItem(b.getPaymentMethod());
                    dateField.setText(b.getBillDate());

                }else{

                    JOptionPane.showMessageDialog(frame,"Bill Not Found");

                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(frame,"Invalid Bill ID");

            }

        }

        else if(e.getSource()==updateBtn){

            BillingModel b = new BillingModel();

            b.setBillId(Integer.parseInt(billIdField.getText()));
            b.setPatientId(Integer.parseInt(patientIdField.getText()));
            b.setAmount(Double.parseDouble(amountField.getText()));
            b.setPaymentMethod(paymentBox.getSelectedItem().toString());
            b.setBillDate(dateField.getText());

            BillingDAO dao = new BillingDAO();

            if(dao.updateBill(b)){

                loadBillTable();

                JOptionPane.showMessageDialog(frame,"Bill Updated Successfully");

            }else{

                JOptionPane.showMessageDialog(frame,"Update Failed");

            }

        }

        else if(e.getSource()==deleteBtn){

           BillingDAO dao = new BillingDAO();

int confirm = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this bill?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION);

if(confirm != JOptionPane.YES_OPTION){
    return;
}

            if(dao.deleteBill(Integer.parseInt(billIdField.getText()))){

                loadBillTable();

                JOptionPane.showMessageDialog(frame,"Bill Deleted Successfully");

            }else{

                JOptionPane.showMessageDialog(frame,"Delete Failed");

            }

        }

        else if(e.getSource()==clearBtn){

            billIdField.setText("");
            patientIdField.setText("");
            amountField.setText("");
            dateField.setText("");
            paymentBox.setSelectedIndex(0);

        }

        else if(e.getSource()==backBtn){

            frame.dispose();
            new Dashboard();

        }
    }
}