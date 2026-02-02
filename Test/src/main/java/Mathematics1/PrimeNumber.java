package Mathematics1;

import java.util.Arrays;

public class PrimeNumber {
    public static void main(String[] args) {
//        sieveOfEratothenes(50);
        System.out.println("2 to the power of 3:  "+computingPower(2,3));
        System.out.println("3 to the power of 4:  "+computingPower(3,4));
        System.out.println("3 to the power of 1:  "+computingPower(3,1));
        System.out.println("5 to the power of 0:  "+computingPower(5,0));

    }

    static void sieveOfEratothenes(int n){
        boolean[] isPrime = new boolean[n+1];
        Arrays.fill(isPrime,true);

        for (int i = 2; i*i <= n; i++){
            if (isPrime[i]){
                for (int j = i*i; j <= n; j=j+i){
                    isPrime[j] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++){
           if(isPrime[i]){
               System.out.print(i+" ");
           }
        }
    }



    static int computingPower(int x, int n){
        int res = 1;
        for (int i = 0; i < n; i++)
            res = res * x;
        return res;
    }


}



