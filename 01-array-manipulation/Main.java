import java.util.*;

public class Main {
    public static void main(String[] args) {
      int[] num={2,4,2,5,4,7,8};
      for (int i = 0; i < num.length; i++) {

            int c = 0;

            for (int j = 0; j < i; j++) {
                if (num[i] == num[j]) {
                    c++;
                    break;
                }
            }

            if (c == 0) {
                System.out.print(num[i] + " ");
            }
        }
    }
    }
