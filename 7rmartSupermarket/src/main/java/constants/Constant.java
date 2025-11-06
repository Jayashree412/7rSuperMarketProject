package constants;

public class Constant 
{
	public static final String ERRORLOGIN="Home page is not displayed";
	public static final String LOGOUTFAILURE="Logout Failed";
	public static final String ALERTDISPLAYEDASEXISTINGUSER="Alert! Username already exists.";
	public static final String INCORRECTCREDENTIALS=" Alert! Invalid Username/Password";
	public static final String ALERTDISPLAYEDFORMANAGENEWS="Alert! News Created Successfully";
	public static final String FILEPATH=System.getProperty("user.dir")+"//src//main//resources//TestData.xlsx";//user.dir--user providing the directory.Syntax is same for all path.System.getproperty("user.dir)+ "path of the excel"
	public static final String ATTACHMENTPATH=System.getProperty("user.dir")+"//src//main//resources//images.jpeg";
	public static final String GETBASEURL=System.getProperty("user.dir")+"//src//test//resources//config.properties";
	public static final String ADDCATEGORYALERT="Add category alert is displayed";
}


//constant class-if no change in values we create constant class
//like assertion message,path.