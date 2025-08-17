import java.lang.*;
class Lab4_5
{
public static void main(String[] args)
{
boolean x = true; //ถูก
boolean y = false; //ผิด 
boolean m = x | y;   //true or false =true
System.out.println("m=" + m);
boolean n = x & y;    //true and false = false 
System.out.println("n=" + n);
boolean o = x^ y;       //true xor false  =true 
System.out.println("o=" + o);
boolean p = !x;         //true  not true = false 
System.out.println("p=" + p);
boolean q = !(m | n) & (o | p);    
//m | n → true | false = true
//!(m | n) → !true = false
//o | p → true | false = true
//false & true = false

System.out.println("q=" + q);
}
}