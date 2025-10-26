public class Java_String {
    public static void main(String[] args) {

        // string class
        // string builder and string buffer

        StringBuilder sb = new StringBuilder("My name is Ritesh, ");
        sb.append("my age is : ");
        sb.append(20);
        System.out.println(sb);

//        string class
        int age = 20;
        System.out.printf("My age is %d", age); // this is format specifier

        System.out.printf("PI value is %.2f", Math.PI);

        // two types of memory
//        stack memory and heap memory

        String str1 = "Ritesh";    // string pool
        String str2 = "Ritesh";    // string pool
        // string pool makes the string once and we can access this string address
        // with different objects.
        String str3 = new String("abc");   // heap memory

    }
}
