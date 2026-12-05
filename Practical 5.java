
class StringBoxing {
    public static void main(String[] args) {

        // String operations
        String s1 = "Hello";
        String s2 = "Java";

        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);

        System.out.println("Length: " + s1.length());
        System.out.println("Concatenation: " + s1.concat(s2));
        System.out.println("Uppercase: " + s1.toUpperCase());
        System.out.println("Lowercase: " + s2.toLowerCase());
        System.out.println("Character: " + s1.charAt(1));
        System.out.println("Equals: " + s1.equals(s2));

        // Boxing
        int a = 10;
        Integer obj = Integer.valueOf(a);

        System.out.println("Boxing: " + obj);

        // Unboxing
        int b = obj.intValue();

        System.out.println("Unboxing: " + b);
    }
}
