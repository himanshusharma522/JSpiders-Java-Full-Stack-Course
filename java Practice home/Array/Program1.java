class Program1
{
public static void main(String[] args)
{


byte [] arr= {12, 56, 34, 11, 90, 45};


//access obj ref

System.out.println(arr);

//access length

System.out.println(arr.length);


//access all the index element

System.out.println(arr[0]);
System.out.println(arr[1]);
System.out.println(arr[2]);
System.out.println(arr[3]);
System.out.println(arr[4]);
System.out.println(arr[5]);


//change the value


arr[0]=3;
arr[1]=4;
arr[2]=5;
arr[3]=6;
arr[4]=7;
arr[5]=8;


//reccess the all index element

System.out.println(arr[0]);
System.out.println(arr[1]);
System.out.println(arr[2]);
System.out.println(arr[3]);
System.out.println(arr[4]);
System.out.println(arr[5]);

}
}