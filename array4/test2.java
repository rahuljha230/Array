package array4;

public class test2
{
    String fun(String str)
    {
        String g = "";
        int i;
        for(i = str.length()-1 ; i>=0 ; i--)
        {
            g =g + str.charAt(i);

        }
     return g ;
    }
    public static void main(String[] args)
    {
       String str = "hello";
       test2 obj = new test2();
       String g = obj.fun(str) ;
        System.out.println(g);
    }
}
