
import java.sql.*;
import java.util.*;
public class PropertiesDemo{
    public static void main(String[] args) {
        Properties props=new Properties();
        try {
            props.load(PropertiesDemo.class.getResourceAsStream("dbprop.properties"));
            String url=props.getProperty("url");
            String user=props.getProperty("user");
            String password=props.getProperty("password");

            Connection con=DriverManager.getConnection(url, user, password);
            System.out.println("Connections established Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}