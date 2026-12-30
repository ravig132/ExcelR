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


        byte b1 = 5 ;

        short b2 = b1 ;
        int b3 =b1 ;
        long b4 = b1 ;
        float b5 = b1 ;
        double b6 = b1 ;



        //short to int long float double

        short s1 = 90 ;
        int s2=s1 ;
        long s3 = s1 ;
        float s4 = s1 ;
        double s5= s1 ;


//        int to long float double

        int i1 = 400 ;
        long i2 = i1 ;
        float i3 = i1 ;
        double i4 = i1 ;


//        long to float double

        long l1 = 70909080 ;
        float l2 = l1 ;
        double l3 = l1 ;

//        float to double

        float f1 = 1.4f ;

        double f2 = f1 ;

//        char to int long float double
        char c1 = 'a' ;
        int c2 = c1 ;
        long c3 = c1 ;
        float c4 = c1  ;
        double c5 = c1 ;


        System.out.println("23 Primitive Type Conversions");
        System.out.println("================================");

// Source variables
        byte byteValue = 10;
        short shortValue = 20;
        char charValue = 'A';
        int intValue = 100;
        long longValue = 1000L;
        float floatValue = 10.5f;
        double doubleValue = 100.55;

// 1. byte to short
        short byteToShort = (short) byteValue;
        System.out.println("1. Byte to Short: " + byteToShort);

// 2. byte to char
        char byteToChar = (char) byteValue;
        System.out.println("2. Byte to Char: " + byteToChar);

// 3. byte to int
        int byteToInt = (int) byteValue;
        System.out.println("3. Byte to Int: " + byteToInt);

// 4. byte to long
        long byteToLong = (long) byteValue;
        System.out.println("4. Byte to Long: " + byteToLong);

// 5. byte to float
        float byteToFloat = (float) byteValue;
        System.out.println("5. Byte to Float: " + byteToFloat);

// 6. byte to double
        double byteToDouble = (double) byteValue;
        System.out.println("6. Byte to Double: " + byteToDouble);

// 7. short to byte
        byte shortToByte = (byte) shortValue;
        System.out.println("7. Short to Byte: " + shortToByte);

// 8. short to char
        char shortToChar = (char) shortValue;
        System.out.println("8. Short to Char: " + shortToChar);

// 9. short to int
        int shortToInt = (int) shortValue;
        System.out.println("9. Short to Int: " + shortToInt);

// 10. short to long
        long shortToLong = (long) shortValue;
        System.out.println("10. Short to Long: " + shortToLong);

// 11. short to float
        float shortToFloat = (float) shortValue;
        System.out.println("11. Short to Float: " + shortToFloat);

// 12. short to double
        double shortToDouble = (double) shortValue;
        System.out.println("12. Short to Double: " + shortToDouble);

// 13. char to byte
        byte charToByte = (byte) charValue;
        System.out.println("13. Char to Byte: " + charToByte);

// 14. char to short
        short charToShort = (short) charValue;
        System.out.println("14. Char to Short: " + charToShort);

// 15. char to int
        int charToInt = (int) charValue;
        System.out.println("15. Char to Int: " + charToInt);

// 16. char to long
        long charToLong = (long) charValue;
        System.out.println("16. Char to Long: " + charToLong);

// 17. char to float
        float charToFloat = (float) charValue;
        System.out.println("17. Char to Float: " + charToFloat);

// 18. char to double
        double charToDouble = (double) charValue;
        System.out.println("18. Char to Double: " + charToDouble);

// 19. int to byte
        byte intToByte = (byte) intValue;
        System.out.println("19. Int to Byte: " + intToByte);

// 20. int to short
        short intToShort = (short) intValue;
        System.out.println("20. Int to Short: " + intToShort);

// 21. int to char
        char intToChar = (char) intValue;
        System.out.println("21. Int to Char: " + intToChar);

// 22. int to long
        long intToLong = (long) intValue;
        System.out.println("22. Int to Long: " + intToLong);

// 23. int to float
        float intToFloat = (float) intValue;
        System.out.println("23. Int to Float: " + intToFloat);





    }

}
