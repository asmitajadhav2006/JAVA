package Javaproblem;

public class BitwiseOperator {
     public static void main(String[] args) {
        /*int a=5;
        int b=6;
        System.out.println("Bitwise AND of a and b is: " + (a & b));
        System.out.println("Bitwise OR of a and b is: " + (a | b));
        System.out.println("Bitwise XOR of a and b is: " + (a ^ b));
        System.out.println("Bitwise NOT of a is: " + (~a));
        System.out.println("Bitwise NOT of b is: " + (~b));
        System.out.println("Left shift of a by 1 is: " + (a << 1));
        System.out.println("Right shift of b by 1 is: " + (b >> 1));
        System.out.println("Unsigned right shift of b by 1 is: " + (b >>> 1));
        System.out.println("Left shift of b by 2 is: " + (b << 2));
        System.out.println("Right shift of a by 2 is: " + (a >> 2));*/
// in left shift if the number is multiplied by 2 and in right shift the number is divided by 2
      /*  int a=5;
        for(int i=1;i<=32;i++){
            System.out.println("Left shift of a by "+i+" is: " + (a << i));
            System.out.println("Right shift of a by "+i+" is: " + (a >> i));

        
        int n=100;
            for(int i=1;i<=10;i++){
            System.out.println("Left shift of a by "+i+" is: " + (n << i));
            System.out.println("Right shift of a by "+i+" is: " + (n >> i)); 
        

        int a = 8;

        System.out.println(a >>> 1);
        System.out.println(a >>> 2);
        //even odd old method

        int a = 8;
        if(a%2==0){
            System.out.println("Even number");
        }
        else{
            System.out.println("Odd number");
        }
    
    int n=11;
    if((n & 1)==0){
        System.out.println("Even number");
    }
    else{
        System.out.println("Odd number");
    } */
   //to check the number the set bit one is present or not
   /*int n=5;
   int count=0;
    while(n>0){
        if((n & 1)==1){
            count++;
        }
        n=n>>1;
    }
    System.out.println("Number of set bits: " + count);

int n=0;
int count=0;
while(n!=0){
    if((n&1)!=0){
        count++;
    }
    n=n>>>1;
}
System.out.println("Number of set bits: " + count);
   //to check the number is power of 2 or not
   int n=16;
    if((n & (n-1))==0){
          System.out.println("Power of 2");
     }
     else{
          System.out.println("Not a power of 2");

    }
   //Swap two numbers without using third variable
    int a=5;
    int b=10;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swapping: a = " + a + ", b = " + b);
}*/

//Find the unique element in an array where every element appears twice except for one

      /*  int[] arr = {2, 3, 5, 4, 3, 2, 4};

        int unique = 0;

        for (int i = 0; i < arr.length; i++) {
            unique = unique ^ arr[i];
        }

        System.out.println("Unique element is: " + unique);
    }*/

        int n = 12;

        int result = n & (n - 1);

        System.out.println("Original number: " + n);
        System.out.println("After removing last set bit: " + result);
        System.out.println("Last set bit of " + n + " is: " + (n & -n));
    }
}



