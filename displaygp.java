package loop;
// display this Gp 1,2,4,8,16,34....

import java.util.Scanner;
// break:
//loop = body repeat until condition is false
// break = an break the loop
public class displaygp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n= sc.nextInt();
        int a=1,r=2 ;
        for(int i=1;i<=n;i++){
            System.out.println(a+" ");
            a*=r;
        }



    }
}
