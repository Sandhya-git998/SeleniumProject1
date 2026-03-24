package Automation.WebApp;


	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Statement;

	public class DBProgram{

		public void db_connection() throws ClassNotFoundException, SQLException {
			Class.forName("com.mysql.cj.Driver");
			//1st parameter should be the dabatase , location,port and schema_name
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schema_name", "username", "pswrd");
			//first we create a statement to be executed ,which will be place holder for the query we want to run
			Statement s = con.createStatement();
			//result set is a 2d array available to store data sets.
			ResultSet rs = s.executeQuery("select * from schema_name.table_name");
			while(rs.next()) {
				System.out.print(rs.getString("colom_name"+"	"));
				System.out.println(rs.getString("colom_name"));
			}}
		public static void main(String[] args) {
			DBProgram dbp = new DBProgram();
			dbp.mysqlDatabaseConnection();
		}
		private void mysqlDatabaseConnection() {
			// TODO Auto-generated method stub
			
		}


}
