import java.util.Scanner;

public class ReverseNumber_LeetCode {

    public static int reverseInt(int nums)
    {
        long rem = 0;
        while (nums > 0)
        {
            rem = rem * 10 + nums % 10;
            nums /= 10;
        }

        if (rem < Integer.MIN_VALUE || rem > Integer.MAX_VALUE) {
            return 0;
        }

        return (int) rem;
    }

    public static void reverse(int nums){

        int result;

        if (nums > 0){
            result = reverseInt(nums);
            System.out.print(result);
        }
        else{
            int negativeInt = -nums;
            result = -reverseInt(negativeInt);
            System.out.print(result);
        }
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        reverse(userInt);
    }
}
