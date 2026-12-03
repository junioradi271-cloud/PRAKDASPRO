package pertemuan13;

import java.util.Arrays;

public class Numbers26 {
    public static void main(String[] args) {
        int[][] MyNumbers = new int[3][];
        MyNumbers[0] = new int[5];
        MyNumbers[1] = new int[3];
        MyNumbers[2] = new int[1];

        for (int i = 0; i < MyNumbersa.length; i++) {
            System.out.println(Arrays.deepToString(MyNumbers));
        }
        for (int i = 0; i < MyNumbers.length; i++) {
    System.out.println("Panjang baris ke-" + (i + 1) + ": " + MyNumbers[i].length);
        }

        MyNumbers[0] = new int[7];
        System.out.println("Panjang array utama: " + MyNumbers.length);
        System.out.println("Panjang baris pertama: " + MyNumbers[0].length);
    }

}
