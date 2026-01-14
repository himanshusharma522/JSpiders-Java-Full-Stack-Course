class Product
{
	static int product_id;
	static String name="Tecno Spark Go Plus";
	int price=12000;
	String brand="Tecno";
	
	public static void display_details()
	{
	System.out.println(product_id);
	System.out.println(name);
	}
	
	public void updated_price()
	{
	System.out.println(price);
	System.out.println(brand);
	}
	public static void main(String[] args)
	{
	System.out.println(product_id);
	System.out.println(name);
	System.out.println(new Product().price);
	System.out.println(new Product().brand);
	display_details();
	new Product().updated_price();
	Product p=new Product();
	p.updated_price();
	System.out.println(p);
	
	new Product();
	new Product();
	new Product();
	new Product();
	new Product();
	
	System.out.println(new Product());
	System.out.println(new Product());
	System.out.println(new Product());
	System.out.println(new Product());
	System.out.println(new Product());
	
	Product p1=new Product();
	Product p2=new Product();
	Product p3=new Product();
	Product p4=new Product();
	Product p5=new Product();
	
	System.out.println(p1 );
	System.out.println(p2);
	System.out.println(p3);
	System.out.println(p4);
	System.out.println(p5);

	}
}