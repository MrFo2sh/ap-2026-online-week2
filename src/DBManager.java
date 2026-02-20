
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DBManager {

    static String connStr = "jdbc:derby:db/AAST;create=true";

    static void initDatabase() {
       try {
            Connection conn = DriverManager.getConnection(connStr);

            Statement stmt = conn.createStatement();

            stmt.execute("create table users (id int, name varchar(25), email varchar(25), password varchar(25), primary key (id))");

            conn.close();
       } catch (SQLException e) {
            System.out.println("Table already created!");
       }
    }


    static void insertUser(User user) {
      try {
            Connection conn = DriverManager.getConnection(connStr);

            PreparedStatement pstmt = conn.prepareStatement("insert into users values (?,?,?,?)");

            pstmt.setInt(1, user.getId());
            pstmt.setString(2, user.getName());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getPassword());

            pstmt.execute();

            conn.close();
      } catch (SQLException e) {
        System.out.println("Error inserting user to DB:" + e.getMessage() );
      }
    }


    static void deleteUserById(int id){
        try {
            Connection conn = DriverManager.getConnection(connStr);

            PreparedStatement pstmt = conn.prepareStatement("delete from users where id = ?");
            pstmt.setInt(1, id);

            pstmt.execute();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error deleting user: " + e.getMessage());
        }
    }



    static ArrayList<User> findAllUsers(){
        ArrayList<User> users = new ArrayList();
        Connection conn = null;
        try {
            
            conn = DriverManager.getConnection(connStr);
            Statement stmt = conn.createStatement();
            ResultSet result =  stmt.executeQuery("select * from users");

            while(result.next()){
                int id = result.getInt("id");
                String name = result.getString("name") ;
                String email= result.getString("email") ;
                String password= result.getString("password") ;

                User u = new User(id, name, email, password);
                users.add(u);
            }

        } catch (SQLException e) {
            System.out.println("Error selecting users: "+ e.getMessage());
        }
        finally{
            if(conn != null)
                try {
                    conn.close();
                } catch (SQLException e) {
                }
        }
        return users;
    }



    static User login(String email, String password) throws SQLException{

        Connection conn = DriverManager.getConnection(connStr);

        PreparedStatement pstmt = conn.prepareStatement(
        "select * from users where email = ? and password = ?");

        pstmt.setString(1, email);
        pstmt.setString(2, password);


        ResultSet result = pstmt.executeQuery();

        if(result.next()){
            int id = result.getInt("id");
            String name = result.getString("name");

            User u = new User(id, name, email, password);
            return u;
        }

        conn.close();

        return null;
    }


}
