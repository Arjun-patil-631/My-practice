
import java.util.*;
import java.io.*;
import com.mongodb.client.*;
import org.bson.document.*;


public class MongodbDemo{
    public static void main(String[] args) {
        Properties props=new Properties();
        try {
            props.load(Properties.class.getResourceAsStream("mongodb.properties"));

            String url=props.getProperty("url");
            String database=props.getProperty("database");

            MongoClient 
        } catch (Exception e) {
        }
    }
}