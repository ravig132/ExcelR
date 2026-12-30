public class dataTypePrim {
    public static void main (String [] args ){

        System.out.println("Primitive Data Types in Java");
        System.out.println("--------------------------------");

// byte
        System.out.println("Byte Size: " + Byte.BYTES + " bytes");
        System.out.println("Byte Min: " + Byte.MIN_VALUE);
        System.out.println("Byte Max: " + Byte.MAX_VALUE);

// short
        System.out.println("\nShort Size: " + Short.BYTES + " bytes");
        System.out.println("Short Min: " + Short.MIN_VALUE);
        System.out.println("Short Max: " + Short.MAX_VALUE);

// int
        System.out.println("\nInt Size: " + Integer.BYTES + " bytes");
        System.out.println("Int Min: " + Integer.MIN_VALUE);
        System.out.println("Int Max: " + Integer.MAX_VALUE);

// long
        System.out.println("\nLong Size: " + Long.BYTES + " bytes");
        System.out.println("Long Min: " + Long.MIN_VALUE);
        System.out.println("Long Max: " + Long.MAX_VALUE);

// float
        System.out.println("\nFloat Size: " + Float.BYTES + " bytes");
        System.out.println("Float Min: " + Float.MIN_VALUE);
        System.out.println("Float Max: " + Float.MAX_VALUE);

// double
        System.out.println("\nDouble Size: " + Double.BYTES + " bytes");
        System.out.println("Double Min: " + Double.MIN_VALUE);
        System.out.println("Double Max: " + Double.MAX_VALUE);

// char
        System.out.println("\nChar Size: " + Character.BYTES + " bytes");
        System.out.println("Char Min: " + (int) Character.MIN_VALUE);
        System.out.println("Char Max: " + (int) Character.MAX_VALUE);

// boolean
        System.out.println("\nBoolean Size: JVM dependent");
        System.out.println("Boolean Values: true and false");


    }
}
