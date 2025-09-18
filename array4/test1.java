package array4;

import java.math.BigInteger;

public class test1
{
    public static void main(String[] args)
    {
        BigInteger big1 = new BigInteger("2");
        BigInteger big2 = new BigInteger("4");
        System.out.println(big1.max(big2));
        System.out.println(big1.min(big2));
        System.out.println(big1.gcd(big2));
        //4*2 = gcd * lcm

    }
}
