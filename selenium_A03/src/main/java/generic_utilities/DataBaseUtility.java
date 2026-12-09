package generic_utilities;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataBaseUtility {
	Connection con=null;
	Statement st=null;
	
	public void createToDatabase(String url,String userName,String password) throws Throwable {
		//Driver driver=new Driver();
	//	DriverManager.registerDriver(driver);
		con=DriverManager.getConnection(url,userName,password);
	}

	public ResultSet getDataFromDataBase(String query) throws Throwable {
		st=con.createStatement();
		ResultSet result=st.executeQuery(query);
		return result;
		
	}
	
	public void closeConnection() throws Throwable
	{
		con.close();
	}

}
