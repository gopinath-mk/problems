import java.util.*;

public class Main {
     
static Boolean ispalindrome(String n){
  n=n.replaceAll("\\s","").toLowerCase();
int i=0,j=n.length()-1;
while(i<j)
{
  if(n.charAt(i)!=n.charAt(j))
    return false;
    i++;
    j--;
}
return true;
}


    public static void main(String[] args) {
      String n="Race car";
if(ispalindrome(n)){
  System.out.println("plindrome");
}
else{
  System.out.println("not a palindrome");
}

    }
}