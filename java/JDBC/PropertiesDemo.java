
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Properties;

public class PropertiesDemo {

    public static void main(String[] args) {
        Properties props = new Properties();
        try {
            InputStream is = PropertiesDemo.class.getResourceAsStream("dbprop.properties");

            if (is == null) {
                throw new FileNotFoundException("File not found");
            }

            props.load(is);
            String url = props.getProperty("url");
            String user = props.getProperty("user");
            String password = props.getProperty("password");

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connections established Successfully");
            // Create Statement
            Statement st = con.createStatement();

            // Insert data
            //String query = "INSERT INTO students VALUES (2, 'Nawaz', 'AIML')";

            //Delete data
            String query= "Delete From Students where rollno=1";

            int rows = st.executeUpdate(query);

            System.out.println(rows + " row inserted successfully");
            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
