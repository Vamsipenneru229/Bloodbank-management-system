import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddDonor {

    public void addDonor(String name, int age,
                         String bloodGroup,
                         String phone,
                         String city,
                         String email) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
            "INSERT INTO donors(name, age, blood_group, phone, city, email) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, bloodGroup);
            ps.setString(4, phone);
            ps.setString(5, city);
            ps.setString(6, email);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Donor Added Successfully");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}