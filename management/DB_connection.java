package management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_connection {
static String URL="jdbc:mysql://localhost:3306/student_db";

static String USER="root";
static String PASSWORD="root";
public static Connection  connect() throws SQLException {
	return DriverManager.getConnection(URL,USER,PASSWORD);
}
}
