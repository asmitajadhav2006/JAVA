package practice;

public class add {
    public static void main(String[] args) {
      /*   int a=5;
        int b=8;
        int sum=  a +  b;
        System.out.println("Addition of " + a + " and " + b + " is: " + sum);
    }    
   int a=5;
   if((a % 2) == 0){
        System.out.println("Even number");
    }
    else{
        System.out.println("Odd number");
    }
   int a=19;
   int s=25;
   int d=34;
   if((a > s) && (a > d)){
        System.out.println(a + " is the largest number");
    }
    else if((s > a) && (s > d)){
        System.out.println(s + " is the largest number");
    }
    else{
        System.out.println(d + " is the largest number");
    }

   int a=5;
   int b=6;
   int temp=a;
   a=b;
   b=temp;
   System.out.println("After swapping: a = " + a + ", b = " + b);
   int a=6;
   int fact=1;
    for(int i=1;i<=a;i++){
          fact=fact*i;
    }
    System.out.println("Factorial of " + a + " is: " + fact);
}


        int num = 7;
        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num / i; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}

        int num = 1234;
        int reverse = 0;

        while (num != 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        System.out.println(reverse);
    }
        int num = 121;
        int original = num;
        int reverse = 0;

        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (original == reverse) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
        int a = 0, b = 1;
        int n = 10;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int next = a + b;
            a = b;
            b = next;
        }
        int num = 1234;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }

        System.out.println("Sum = " + sum);
    }

    }

        String str = "Java";
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println(reverse);
    }
}*/
        String str = "Java Programming";
        int count = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' ||
                ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("Vowels = " + count);
    }
}




