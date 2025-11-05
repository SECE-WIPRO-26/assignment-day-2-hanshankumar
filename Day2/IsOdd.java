

public class IsOdd {
    
    public static int isOdd(int n) {
        if (n == 0)
            return 1; // zero is NOT odd
        if (n % 2 != 0)
            return 2;
        else
            return 1;
    }

    public static void main(String[] args) {
        System.out.println(isOdd(7));     
        System.out.println(isOdd(10));    
        System.out.println(isOdd(0));     
    }
}

    

