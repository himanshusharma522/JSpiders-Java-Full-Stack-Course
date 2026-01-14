class Customer
{
public static int customerId;
public String name;
public int age=22;
public static char gender='M';

private static long phoneNumber;
private String	Email="hello@gmail.com";
private String	address="kaman gate deeg";
private static String city="Deeg";	

protected static String	state;
protected String country;
protected long accountBalance=124323l;
protected static String	membershipType="silver";

static String accountNumber;
String dateOfJoining;
String status="Active";
static int creditScore=467;


	static String customer_name;
	static int customer_id=3532;
	int password=8795;
	int regular_customer; 
	
	public static void online_customer()
	{
	System.out.println(customerId);
	System.out.println(gender);
	}
	public void offline_customer()
	{
	Customer c=new Customer();
	System.out.println(name);
	System.out.println("------:"+this.name);
	int age=23;
	System.out.println(age);
	System.out.println(c.age);
	}
	
	private static void customer_details()
	{
	System.out.println(phoneNumber);
	System.out.println(city);
	}
	private void onlineCustomerAccount_details()
	{
	Customer c=new Customer();
	String Email="hyhg@gmail.com";
	System.out.println("!!!!!:"+Email);
	System.out.println("___:"+address);
	System.out.println("---:"+this.Email);
	System.out.println("===:"+c.address);
	}
	
	protected static void offlineCustomerAccount_details()
	{
	System.out.println(state);
	System.out.println(membershipType);
	}
	protected void getCustomer()
	{
	System.out.println(country);
	System.out.println(accountBalance);
	}
	
	static void getOffline_Customer()
	{
	System.out.println(accountNumber);
	System.out.println(creditScore);
	}
	
	void getOnline_Customer()
	{
	System.out.println(dateOfJoining);
	System.out.println(status);
	}
	
	
	public static void main(String[] args)
	{
	Customer c=new Customer();
	System.out.println(customer_name);
	System.out.println(customer_id);
	System.out.println(new Customer().password);
	System.out.println(new Customer().regular_customer);
	
	online_customer();
	new Customer().online_customer();
	new Customer().offline_customer();
	
	Customer d=new Customer();
	c.offline_customer();
	System.out.println(c);
	//c.offline_customer();
	
	new Customer();
	new Customer();
	new Customer();
	new Customer();
	new Customer();
	System.out.println(new Customer());
	System.out.println(new Customer());
	System.out.println(new Customer());
	System.out.println(new Customer());
	System.out.println(new Customer());
	Customer c1=new Customer();
	Customer c2=new Customer();
	Customer c3=new Customer();
	Customer c4=new Customer();
	Customer c5=new Customer();
	
	System.out.println(c1);
	System.out.println(c2);
	System.out.println(c3);
	System.out.println(c4);
	System.out.println(c5);
	
	
	System.out.println("customerId:"+customerId);
	System.out.println("name:"+c1.name);
	System.out.println("age:"+c1.age);
	System.out.println("gender:"+gender);
	System.out.println("phoneNumber:"+phoneNumber);
	System.out.println("Email:"+c1.Email);
	System.out.println("address:"+c1.address);
	System.out.println("city:"+city);
	System.out.println("state:"+state);
	System.out.println("country:"+c1.country);
	System.out.println("accountBalance:"+c1.accountBalance);
	System.out.println("membershipType:"+membershipType);
	System.out.println("accountNumber:"+accountNumber);
	System.out.println("passout:"+c1.dateOfJoining);
	System.out.println("status:"+c1.status);
	System.out.println("creditScore:"+creditScore);
	
	
	
	online_customer();
	new Customer().offline_customer();
	customer_details();
	new Customer().onlineCustomerAccount_details();
	offlineCustomerAccount_details();
	new Customer().getCustomer();
	getOffline_Customer();
	new Customer().getOnline_Customer();
	}
}