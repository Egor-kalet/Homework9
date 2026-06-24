import java.lang.reflect.Array;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        /// Задача 1
        System.out.println("Задача 1");

        int[] inputArray1 = {5000, 3000, 8000, 6000, 4000};
        int maxSum = 0;
        int minSum = inputArray1[0];
        int midSum = 0;
        int sum1 = 0;

        for (int i = 0; i < inputArray1.length; i++){
            if(inputArray1[i] > maxSum){
                maxSum = inputArray1[i];
            }

            if(inputArray1[i] < minSum){
                minSum = inputArray1[i];
            }

            sum1 += inputArray1[i];
        }
        midSum = sum1 / (inputArray1.length);

        int[] outputArray1 = {sum1, maxSum, minSum, midSum};
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));

        /// Задача 2
        System.out.println("Задача 2");

        int[] inputArray2 = {5000, 3000, 8000, 6000, 4000};
        double[] outputArray2 = new double[5];
        for (int i = 0; i < inputArray2.length; i++){
            outputArray2[i] = inputArray2[i] * 0.13;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));


        /// Задача 3
        System.out.println("Задача 3");


        int[] inputArray3 = {5000, 3000, 8000, 6000, 4000};
        boolean[] outputArray3 = new boolean[5];

        for (int i = 0; i < inputArray3.length; i++){
            if (inputArray3[i] > 5000) {
                outputArray3[i] = true;
            }else {
                outputArray3[i] = false;
            }
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));


        /// Задача 4
        System.out.println("Задача 4");

        int[] inputArray4 = {5000, 3000, -8000, 6000, -4000};
        boolean[] outputArray4 = new boolean[5];

        for (int i = 0; i < inputArray3.length; i++){
            if (inputArray4[i] >= 0) {
                outputArray4[i] = true;
            }else {
                outputArray4[i] = false;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));

        /// Задача 5
        System.out.println("Задача 5");


        int[] inputArray5 = {5000, 3000, -8000, 6000, -4000};
        boolean[] outputArray5 = new boolean[5];
        int totalRentMonths = 0;

        for (int i = 0; i < inputArray5.length; i++){
            if (inputArray5[i] > 0){
                outputArray5[i] = true;
                totalRentMonths++;
            }
        }
        System.out.println("Количество рентабельных месяцев:" + totalRentMonths);
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));



    }
}