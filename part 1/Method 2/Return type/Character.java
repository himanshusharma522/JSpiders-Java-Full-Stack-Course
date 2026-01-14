class Character
{
public static void character(char c)
{
if(c>='A' && c<='Z')
{
System.out.println("Character is uppercase");
}
else if(c>='a' && c<='z')
{
System.out.println("Character is lowercase");
}
else if(c>='0' && c<='9')
{
System.out.println("Character is digit");
}
else
{
System.out.println("Character is special character");
}
return;
}

public static void m1()
{
character('A');
//Character x= new Character();
//x.character('a');
//this.character('6');
return;
}

public static void main(String[] args)
{
//Character x1= new Character();
//x1.m1();
character(char c);
m1();
}
}
