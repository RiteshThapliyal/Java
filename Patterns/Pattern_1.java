/*
A A A A A
1 2 3 4
C C C
1 2
E
*/

package Patterns;

public class Pattern_1 {
    public static void main(String[] args) {
        int k = 65;
        for (int i = 1; i <= 5; i++){
            for (int j = 1; j <= 5 - i + 1; j++){
                if (i % 2 == 0){
                    System.out.print(j + " ");
                }
                else{
                    System.out.print((char) k + " ");
                }
            }
            if (i % 2 == 0){
                k = k + 2;
            }
            System.out.println();
        }
    }
}
