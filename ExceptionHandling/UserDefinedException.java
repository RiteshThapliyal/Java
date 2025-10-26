package ExceptionHandling;

class compileTimeError extends Exception{
    compileTimeError(String query){
        super(query);
    }
}

public class UserDefinedException {

    public static void divideCheck(int a, int b) throws compileTimeError{
        if (b == 0) {
            throw new compileTimeError("Denominator canNot be Zero.");
        } else{
            System.out.println("Output: " + a / b);
        }
    }

    public static void main(String[] args){
        int a = 7;
        int b = 0;
        try {
            divideCheck(a, b);
        } catch (compileTimeError exception) {
            System.out.println("Divide Error : " + exception.getMessage());
        }
    }
}
