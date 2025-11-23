package melen;

import java.util.Scanner;

public class calc {


    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
  //  System.out.println("whats your best time in silksong (minutes)");
   // int time = scanner.nextInt();
     //  if(time>100) {System.out.println("ur lowk ahh");

    //}else{



     //  System.out.println(sum);

      // for(int i = 1000; i<3000-950 ;i=i+4){
        //   System.out.println(i);
      // }


    boolean InUse =true;

    while(InUse == true){
    System.out.println("First number");
    int no1 = scanner.nextInt();
    System.out.println("Seconde number");
    int no2 = scanner.nextInt();
    System.out.println("is your operation addition or subtraction");
    boolean AddOrSub = scanner.nextBoolean() ;
    if (AddOrSub) {
        System.out.println("is your operation addition");
        boolean IsAdd = scanner.nextBoolean();
        if(IsAdd) {
            int addprod = no1 + no2;
            System.out.println(addprod);
        }else {
            int subprod= no1 -no2;
            System.out.println(subprod);
        }

        }else {
        System.out.println("is your operation multiplication");
        boolean ismult = scanner.nextBoolean();
        if(ismult){
            int multprod = no1 * no2;
            System.out.println(multprod);
        }else {
            float divprod = (float) no1 / no2;
            System.out.println(divprod);
        }
    }
    System.out.println("do you have another calculation to calculate");
     InUse = scanner.nextBoolean();


    }

}}