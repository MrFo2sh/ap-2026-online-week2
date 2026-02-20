
import java.sql.SQLException;
import java.util.ArrayList;




public class Main {

	public static void main(String[] args) {
		DBManager.initDatabase();
		// User u1 = new User(1, "Mohamed", "mo@test.com", "asdf1234");
		DBManager.insertUser(new User(1, "Mohamed", "mo@test.com", "asdf1234"));
		DBManager.insertUser(new User(2, "Omar", "omar@test.com", "asdf1234"));
		
		System.out.println("User insert successfully!");


		// DBManager.deleteUserById(1);
		// System.out.println("User deleted!");

		ArrayList<User> foundUsers = DBManager.findAllUsers();


		try {
			User u = DBManager.login("omar3@test.com", "asdf1234");
			System.out.println("Logged in user: "+ u);
		} catch (SQLException e) {
		}
	}

}
