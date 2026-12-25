import java.util.*;

class Demo{
    public static int factorial(int n){
        if(n <= 1){
          return  1;
        }
        return n * factorial(n-1);
    }

    public static List<Integer> printFactors(int n){
        System.out.println("Factors of "+n+" are : ");
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 1;i<=n/2;i++){
        if(n % i == 0){
            res.add(i);
        }
     }
     res.add(n);
      return res;
    }

    public static int HCF(int num1,int num2){
        if(num1 <0 || num2 <0){
            return 1;
        }
        if(num1 == num2){
            return num1;
        }
        int min = num1 < num2 ? num1 : num1;
        int hcf = 1;
        for(int i=1;i<=min;i++){
         if(num1 % i == 0 && num2 % i == 0){
            hcf = i;
         }
        }
        return hcf;
    }

    public static void printZig(int n){
        int k = 0;
       while (k <= n/2) {
        if(n % 2 !=0 && k == n/2){
            System.out.print(k+1);
        }else{
            if(k != n/2){
              System.out.print((k+1)+" "+(n-k)+" ");
            }
        } 
         k++;
       }
       System.out.println();
    }

    public static double naturalLog(int n){
       double x = n-1;
        double res = 0;
        double diff = 1;
        int count = 1;
        while (Math.abs(diff) >0.0001 ) {
            double temp = res;
            if(count % 2 == 0){
                res -= Math.pow(x, count) /count;
            }else{
                res += Math.pow(x, count)/count;
            }
            
            diff = res-temp;
            count++;
        }
        return res;
    }

    public static int[] subarray(int[] arr,int target){
        int left = 0;
        int sum = 0;
        for(int i =0;i<arr.length;i++){
           sum += arr[i];

           while (target < sum && left < i) {
            sum -= arr[left];
            left++;
           }

           if(sum == target){
            return new int[] {left,i};
           }
        }

        return new int[] {-1,-1};
    }
    public static void main(String[] args){
        // Write a program to print the factorial of a number entered by the user.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int input = sc.nextInt(); 
        System.out.println(factorial(input));

        // Write a program to print all factors of a number using a for loop. 
        System.out.println(printFactors(input));

        // Write a program to find HCF or GCD (Greatest Common Divisor) of two numbers using a for loop. 
        System.out.println("Enter number n1 and n2 for HCF");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println(HCF(n1,n2));
         sc.close();

        //  Print numbers from 1 to n in zig-zag form:
        printZig(input);

        // Print the natural log of any number n using the while loop concept . 
       System.out.println( naturalLog(2));

    // Find subarray with given sum.
         int res[] = subarray(new int[] {2,3,4,7,10}, 10);
         for(int ele: res){
            System.out.println(ele);
         }
    }
}