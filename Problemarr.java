//FOR GIVEN ARRAY DO SUM, AVERAGE, MINIMUM, MAXIMUM

public class Problemarr {
    public static void main(String[] args) {
        int[]num= {15,19,29,10,28};
        int sum = num[0]+num[1]+num[2]+num[3]+num[4]; 
        // int sum = sum + num[i];
        System.out.println(sum);

        int avg = sum/num.length;
        System.out.println(avg);

        int min;
        if (num[0] < num[1]) {
            min = num[0];
        } else {
            min = num[1];
        }
        System.out.println(min);

        int max = num[0];
        for (int i = 1; i < num.length; i++) {
            if (num[i] > max) {
                max = num[i];
            }
        }
        System.out.println(max);
    }
}

    

