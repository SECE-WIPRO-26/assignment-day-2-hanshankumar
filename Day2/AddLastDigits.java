

public class AddLastDigits {
  
    public static int addLastDigits(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        int ld1 = a % 10;
        int ld2 = b % 10;
        return ld1 + ld2;
    }

    public static void main(String[] args) {
        System.out.println(addLastDigits(267, 154));    
        System.out.println(addLastDigits(267, -154));   
        System.out.println(addLastDigits(-267, -154));  
    }
}

    

