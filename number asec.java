import java.util.*;

public class Main {
    public static void main(String[] args) {
      int[] num={5,2,9,1,5,6};
     for (int i=0;i<num.length ;i++ )
     {
      for (int j=i;j<num.length;j++ )
      {
        if(num[i]>num[j]){
          int temp=num[i];
          num[i]=num[j];
          num[j]=temp;
        }
      }

     }
     System.out.println(Arrays.toString(num)); 
     
    }
}