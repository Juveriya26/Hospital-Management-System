package ui.model.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import ui.model.BillingModel;
import ui.model.database.DBConnection;

public class BillingDAO {

    // Add Bill
    public boolean addBill(BillingModel b) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO billing(bill_id,patient_id,amount,payment_method,bill_date) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

           ps.setInt(1, b.getBillId());
ps.setInt(2, b.getPatientId());
ps.setDouble(3, b.getAmount());
ps.setString(4, b.getPaymentMethod());
ps.setString(5, b.getBillDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // View Bills
    public ArrayList<BillingModel> getBills() {

        ArrayList<BillingModel> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM billing");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                BillingModel b = new BillingModel();

                b.setBillId(rs.getInt("bill_id"));
                b.setPatientId(rs.getInt("patient_id"));
                b.setAmount(rs.getDouble("amount"));
                b.setPaymentMethod(rs.getString("payment_method"));
                b.setBillDate(rs.getString("bill_date"));

                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // Search Bill
public BillingModel searchBill(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM billing WHERE bill_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            BillingModel b = new BillingModel();

            b.setBillId(rs.getInt("bill_id"));
            b.setPatientId(rs.getInt("patient_id"));
            b.setAmount(rs.getDouble("amount"));
            b.setPaymentMethod(rs.getString("payment_method"));
            b.setBillDate(rs.getString("bill_date"));

            return b;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}
// Update Bill
public boolean updateBill(BillingModel b){

    try{

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE billing SET patient_id=?, amount=?, payment_method=?, bill_date=? WHERE bill_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, b.getPatientId());
        ps.setDouble(2, b.getAmount());
        ps.setString(3, b.getPaymentMethod());
        ps.setString(4, b.getBillDate());
        ps.setInt(5, b.getBillId());

        return ps.executeUpdate()>0;

    }catch(Exception e){
        e.printStackTrace();
        return false;
    }
}
// Delete Bill
public boolean deleteBill(int id){

    try{

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM billing WHERE bill_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1,id);

        return ps.executeUpdate()>0;

    }catch(Exception e){
        e.printStackTrace();
        return false;
    }
}

}