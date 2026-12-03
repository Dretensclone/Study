public class HelloWorld {
    public static void main(String[] args) {
       short short_min = Short.MIN_VALUE;
       short short_max = Short.MAX_VALUE;

       byte byte_min = Byte.MIN_VALUE;
       byte byte_max = Byte.MAX_VALUE;

       int int_min = Integer.MIN_VALUE;
       int int_max = Integer.MAX_VALUE;

       long long_min = Long.MIN_VALUE;
       long long_max = Long.MAX_VALUE;

       // dhry

       System.out.println("short: " + short_min + ", " + short_max);
       System.out.println("byte: " + byte_min + ", " + byte_max);
       System.out.println("int: " + int_min + ", " + int_max);
       System.out.println("long: " + long_min + ", " + long_max);
    }
}
