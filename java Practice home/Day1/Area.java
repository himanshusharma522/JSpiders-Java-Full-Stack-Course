class Area{
public static void area(double side){
	double area=side*side;
	System.out.println(area);
}
public static void area(double l, double b){
	double rectangle=l*b;
	System.out.println(rectangle);
}

public static void main(String[] args){
	area(5.5d);
	area(5, 8);
}
}