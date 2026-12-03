import java.util.*;

public class Main {



  static boolean isPrime(int n)
  {
    int c=0;

    if (n<=1){
     return false;
    }
   for (int i=1;i<=n;i++ )
   {
     
    if(n%i==0)
    c++;
   } 

   if(c==2)
   {
   return true;
   }

   else{
   return false;
   }
  }

    public static void main(String[] args) {
      int n=41;
      
      if(isPrime(n))
      System.out.println("prime");
      else
      System.out.println("not prime");
    }
}