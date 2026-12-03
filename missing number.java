import java.util.*;

public class Main {
    public static void main(String[] args) {
      int[] num={1,2,4,5,6};
     int sum=0;
      for (int i=0;i<num.length;i++ ){
       sum=sum+num[i];
      } 
       System.out.println(sum);
      int size=num.length+1;
       System.out.println(size);
      int formula=size*(size+1)/2;

      System.out.println(formula-sum);


    }
}