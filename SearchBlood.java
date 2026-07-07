import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchBlood {

    public void search(String bloodGroup) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
            "SELECT * FROM donors WHERE blood_group=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, bloodGroup);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getString("name") +
                        " " +
                        rs.getString("phone")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}