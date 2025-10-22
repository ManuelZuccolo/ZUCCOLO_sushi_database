import java.sql.*;

public class Database
{
    private Connection connect;

    public Database() throws SQLException
    {
        String url = "jdbc:sqlite:Database/sushi.db";
        connect = DriverManager.getConnection(url);
        System.out.println("Database connection established");
    }

    public String selectAll()
    {
        try
        {
            if(connect == null || !connect.isValid(5))
            {
                System.err.println("Database connection is invalid");
                return null;;
            }
        }catch (SQLException e)
        {
            System.err.println("Database connection is invalid");
            return null;
        }

        String query = "SELECT * FROM menu";
        try
        {
            PreparedStatement statement = connect.prepareStatement(query);
            ResultSet piatti = statement.executeQuery();
            while(piatti.next())
            {
                String name = piatti.getString("name");
            }
        }catch (SQLException e)
        {
            System.err.println("Errore" + e.getMessage());
        }
    }
}
