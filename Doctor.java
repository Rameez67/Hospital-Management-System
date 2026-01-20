import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {

    private Connection connection;

    Doctor(Connection connection) {
        this.connection = connection;

    }

    public void viewDoctors() {
        System.out.println("Viewing all Doctors...");
        // Implementation for viewing patients from the database
        try {
            String query = "select * from doctor";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Doctors: ");
            System.out.println("+-----+-----------------+-----------------------+");
            System.out.println("| ID  | Name            | Specialization        |");
            System.out.println("+-----+-----------------+-----------------------+");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String specialization = resultSet.getString("specialization");
                System.out.printf("|%-6s|%-18s| %-19s |\n", id, name, specialization);
                System.out.println("+-----+-----------------+-----------------------+");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int id) {
        String query = "select * from doctor where id = ?";

        try {

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();

        }
        return false;

    }
}
