public class plusOne {
    public static int[] addOne(int[] digits) {
        long s = 0;
        for(int i : digits){
            s = s*10 + (long)i;
        }
        s++;
        int lengthOfNewS = (int) (Math.log10(s) + 1);
        int newArrayLength = (digits.length == lengthOfNewS) ? digits.length : digits.length +1;
        int[] newArray = new int[newArrayLength];
        for(int i = newArrayLength -1;i>=0;i--){
            newArray[i] = (int)(s%10);
            s/=10;
        }
        return newArray;
    }

    public static void main(String[] args) {
        int[] arr = {7,5,4,6,7,8,4,3,2,9,3,3,4,5,3};
        for(int i : addOne(arr)){
            System.out.print(i + "\t");
        }
    }
}
