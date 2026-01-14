class User
{

public static int user_Id;
public String username;
public int Password=21431;
public static String email="ankit@gmail.com";
private static long phone_number;
private String first_name;
private String last_name="Sharma";
private static long date_of_birth=28_07_2003l;
protected static char gender;
protected String address;
protected String city="Sirsa";
protected static String country="India";
static long created_at;
int last_login;
boolean is_active=true; 
static String state="Haryana";


	static String user_name;
	static int user_id=2311;
	int password=8795;
	int blood_group='A'; 
	
	public static void details()
	{
	System.out.println(user_name);
	System.out.println(user_id);
	System.out.println("user name is Abhi");
	System.out.println("User id is 2311");
	}
	public void updated_details()
	{
	System.out.println(password);
	System.out.println(blood_group);
	System.out.println("user password is 8795");
	System.out.println("User blood group is A");
	}
	
	public static void register()
	{
	System.out.println(user_Id);
	System.out.println(email);
	}
	public void login()
	{
	User u=new User();
	String username="ghamu";
	System.out.println(username);
	System.out.println("------:"+this.username);
	String email="hell@gmail.com";
	System.out.println(email);
	System.out.println(u.email);
	}
	
	private static void logout()
	{
	System.out.println(phone_number);
	System.out.println(date_of_birth);
	}
	private void update_profile()
	{
	User u=new User();
	String first_name="Himansh";
	System.out.println("!!!!!:"+first_name);
	System.out.println("___:"+last_name);
	System.out.println("---:"+this.first_name);
	System.out.println("===:"+u.last_name);
	}
	
	protected static void change_password()
	{
	System.out.println(gender);
	System.out.println(country);
	}
	protected void deactivate_account()
	{
	System.out.println(address);
	System.out.println(city);
	}
	
	static void display_info()
	{
	System.out.println(created_at);
	System.out.println(state);
	}
	
	void admin()
	{
	System.out.println(last_login);
	System.out.println(is_active);
	}

	
	public static void main(String[] args)
	{
	User u8=new User();
	
	System.out.println(user_name);
	System.out.println(user_id);
	System.out.println(new User().password);
	System.out.println(new User().blood_group);
	
	details();
	new User().updated_details();
	new User().updated_details();
	
	User u=new User();
	u.updated_details();
	System.out.println(u);
	//updated_details();
	
	new User();
	new User();
	new User();
	new User();
	new User();
	System.out.println(new User());
	System.out.println(new User());
	System.out.println(new User());
	System.out.println(new User());
	
	User u1=new User();
	User u2=new User();
	User u3=new User();
	User u4=new User();
	User u5=new User();
	
	System.out.println(u1);
	System.out.println(u2);
	System.out.println(u3);
	System.out.println(u4);
	System.out.println(u5);
	
	
	System.out.println("user_Id:"+user_Id);
	System.out.println("username:"+u8.username);
	System.out.println("Password:"+u8.Password);
	System.out.println("email:"+email);
	System.out.println("phone_number:"+phone_number);
	System.out.println("first_name:"+u8.first_name);
	System.out.println("last_name:"+u8.last_name);
	System.out.println("date_of_birth:"+date_of_birth);
	System.out.println("gender:"+gender);
	System.out.println("address:"+u8.address);
	System.out.println("city:"+u8.city);
	System.out.println("country:"+country);
	System.out.println("created_at:"+created_at);
	System.out.println("last_login:"+u8.last_login);
	System.out.println("is_active:"+u8.is_active);
	System.out.println("state:"+state);

}
}