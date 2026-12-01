package Day7.ScannerDemo;

import java.util.Scanner;

public class notes {
//    import java.util.Scanner;

    /**
     * Complete Scanner input and validation example.
     * Accepts all 8 primitive data types plus String.
     *
     * Teaching approach:
     * - Read every input as a complete line using nextLine().
     * - Convert numeric text using wrapper-class parse methods.
     * - Repeat input until valid data is supplied.
     * - Catch NumberFormatException for invalid numeric input.
     */
    public class ScannerAllDataTypes {

        // One Scanner is shared by all methods in this program.
        private static final Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            System.out.println("=== JAVA SCANNER INPUT VALIDATION ===\n");

            byte byteValue = readByte("Enter byte (-128 to 127): ");
            short shortValue = readShort("Enter short (-32768 to 32767): ");
            int intValue = readInt("Enter int: ");
            long longValue = readLong("Enter long: ");
            float floatValue = readFloat("Enter float decimal: ");
            double doubleValue = readDouble("Enter double decimal: ");
            char charValue = readChar("Enter exactly one character: ");
            boolean booleanValue = readBoolean("Enter true or false: ");
            String stringValue = readNonEmptyString("Enter your full name: ");

            System.out.println("\n=== VALIDATED INPUTS ===");
            System.out.println("byte    : " + byteValue);
            System.out.println("short   : " + shortValue);
            System.out.println("int     : " + intValue);
            System.out.println("long    : " + longValue);
            System.out.println("float   : " + floatValue);
            System.out.println("double  : " + doubleValue);
            System.out.println("char    : " + charValue);
            System.out.println("boolean : " + booleanValue);
            System.out.println("String  : " + stringValue);
            System.out.println("\nAll inputs were validated successfully!");

            /*
             * This is a standalone program, so we close the Scanner after
             * the final input. Closing a Scanner wrapping System.in also
             * closes System.in. In a larger application where other code
             * still needs keyboard input, keep the shared Scanner open and
             * manage System.in at the application level.
             */
            sc.close();
        }

        // BYTE: parseByte converts text to byte and checks its allowed range.
        private static byte readByte(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                try {
                    return Byte.parseByte(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid byte! Enter a whole number from -128 to 127.");
                }
            }
        }

        // SHORT: parseShort converts text to short and checks its allowed range.
        private static short readShort(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                try {
                    return Short.parseShort(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid short! Enter a whole number from -32768 to 32767.");
                }
            }
        }

        // INT: parseInt accepts whole numbers such as 25, -10 and 0.
        private static int readInt(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid integer! Example of valid input: 25 or -10.");
                }
            }
        }

        // LONG: parseLong accepts whole numbers within the long range.
        private static long readLong(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                try {
                    return Long.parseLong(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid long! Enter a valid whole number.");
                }
            }
        }

        // FLOAT: parseFloat converts decimal text; isFinite rejects NaN/infinity.
        private static float readFloat(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                try {
                    float value = Float.parseFloat(input);
                    if (Float.isFinite(value)) {
                        return value;
                    }
                    System.out.println("Invalid float! Enter a finite decimal number.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid float! Example: 12.5 or -3.25.");
                }
            }
        }

        // DOUBLE: similar to float, but double supports greater precision.
        private static double readDouble(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                try {
                    double value = Double.parseDouble(input);
                    if (Double.isFinite(value)) {
                        return value;
                    }
                    System.out.println("Invalid double! Enter a finite decimal number.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid double! Example: 99.99 or -0.75.");
                }
            }
        }

        // CHAR: accepts exactly one non-whitespace character.
        private static char readChar(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                if (input.length() == 1) {
                    return input.charAt(0);
                }
                System.out.println("Invalid character! Enter exactly one character, such as A or #.");
            }
        }

        // BOOLEAN: explicitly checks true/false; parseBoolean alone treats
        // every text other than "true" as false, which can hide invalid input.
        private static boolean readBoolean(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                if (input.equalsIgnoreCase("true")) {
                    return true;
                }
                if (input.equalsIgnoreCase("false")) {
                    return false;
                }
                System.out.println("Invalid boolean! Type only true or false.");
            }
        }

        // STRING: nextLine accepts spaces; trim removes leading/trailing spaces.
        private static String readNonEmptyString(String message) {
            while (true) {
                System.out.print(message);
                String input = sc.nextLine().trim();
                if (!input.isEmpty()) {
                    return input;
                }
                System.out.println("Name cannot be empty! Please enter some text.");
            }
        }
    }

    /*
     * WHY USE nextLine() FOR ALL INPUTS?
     *
     * Reading each value as a String and then parsing it avoids the common
     * Scanner issue where nextInt() leaves the newline behind and a following
     * nextLine() reads that leftover newline as an empty String.
     *
     * SAMPLE INVALID INPUTS AND VALIDATION:
     *
     * Byte:    200       -> rejected (outside byte range)
     * Short:   hello     -> rejected (not a number)
     * Int:     12.5      -> rejected (int must be a whole number)
     * Long:    999abc    -> rejected (not a valid long)
     * Float:   NaN       -> rejected (not finite)
     * Double:  9.99      -> accepted
     * Char:    AB        -> rejected (more than one character)
     * Boolean: yes       -> rejected (must be true or false)
     * String:  blank     -> rejected (must not be empty)
     *
     * COMPILE AND RUN:
     * javac ScannerAllDataTypes.java
     * java ScannerAllDataTypes
     *
     * TOPICS COVERED:
     * Scanner, nextLine(), wrapper classes, parse methods, try-catch,
     * NumberFormatException, while loop, if-else, String methods,
     * charAt(), validation and resource management.
     */












//    import java.util.Scanner;

    /**
     * SCANNER VALIDATION USING hasNext...() METHODS
     *
     * This version demonstrates Scanner's built-in validation methods:
     * hasNextByte(), hasNextShort(), hasNextInt(), hasNextLong(),
     * hasNextFloat(), hasNextDouble() and hasNextBoolean().
     *
     * Each hasNext...() method checks the next input token WITHOUT consuming it.
     * If the token is valid, the matching next...() method reads the value.
     * If it is invalid, next() consumes the bad token so the user can try again.
     *
     * Save as: ScannerHasNextValidation.java
     */
    public class ScannerHasNextValidation {

        private static final Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {

            System.out.println("==============================================");
            System.out.println("   SCANNER INPUT VALIDATION USING hasNext()");
            System.out.println("==============================================\n");

            // Accepts values from -128 to 127.
            byte byteValue = readByte("Enter byte (-128 to 127): ");

            // Accepts values from -32768 to 32767.
            short shortValue = readShort("Enter short (-32768 to 32767): ");

            // Accepts a valid whole number within the int range.
            int intValue = readInt("Enter an integer: ");

            // Accepts a valid whole number within the long range.
            long longValue = readLong("Enter a long integer: ");

            // Accepts a valid float value.
            float floatValue = readFloat("Enter a float value: ");

            // Accepts a valid double value.
            double doubleValue = readDouble("Enter a double value: ");

            // Scanner does not have hasNextChar().
            // We read a token and check that it contains exactly one character.
            char charValue = readChar("Enter exactly one character: ");

            // hasNextBoolean() accepts only true or false.
            boolean booleanValue = readBoolean("Enter true or false: ");

            /*
             * nextBoolean() leaves the line separator after the token.
             * Consume the rest of that line before reading the full name.
             * Then nextLine() reads the complete name, including spaces.
             */
            sc.nextLine();
            String name = readString("Enter your full name: ");

            // Display all validated values.
            System.out.println("\n============== ACCEPTED INPUTS ==============");
            System.out.println("byte    : " + byteValue);
            System.out.println("short   : " + shortValue);
            System.out.println("int     : " + intValue);
            System.out.println("long    : " + longValue);
            System.out.println("float   : " + floatValue);
            System.out.println("double  : " + doubleValue);
            System.out.println("char    : " + charValue);
            System.out.println("boolean : " + booleanValue);
            System.out.println("String  : " + name);
            System.out.println("\nAll inputs are valid!");

            /*
             * This is a standalone program, so we close Scanner at the end.
             * Closing a Scanner connected to System.in also closes System.in.
             * In a larger application, do not close a shared System.in Scanner
             * while other parts of the application still need keyboard input.
             */
            sc.close();
        }

        // ------------------------------------------------------------
        // BYTE VALIDATION
        // ------------------------------------------------------------

        private static byte readByte(String message) {
            while (true) {
                System.out.print(message);

                // hasNextByte() checks whether the next token is a valid byte.
                if (sc.hasNextByte()) {
                    return sc.nextByte(); // Read the valid byte.
                } else {
                    System.out.println("Invalid input! Enter a byte from -128 to 127.");

                    // Consume the invalid token; otherwise the loop checks it again.
                    String invalidInput = sc.next();
                    System.out.println("You entered: " + invalidInput);
                }
            }
        }

        // ------------------------------------------------------------
        // SHORT VALIDATION
        // ------------------------------------------------------------

        private static short readShort(String message) {
            while (true) {
                System.out.print(message);

                if (sc.hasNextShort()) {
                    return sc.nextShort();
                } else {
                    System.out.println("Invalid input! Enter a whole number from -32768 to 32767.");
                    String invalidInput = sc.next();
                    System.out.println("You entered: " + invalidInput);
                }
            }
        }

        // ------------------------------------------------------------
        // INT VALIDATION
        // ------------------------------------------------------------

        private static int readInt(String message) {
            while (true) {
                System.out.print(message);

                // hasNextInt() returns true only when the next token can be read as int.
                if (sc.hasNextInt()) {
                    return sc.nextInt();
                } else {
                    System.out.println("Invalid input! Please enter a whole number, such as 25.");
                    String invalidInput = sc.next();
                    System.out.println("You entered: " + invalidInput);
                }
            }
        }

        // ------------------------------------------------------------
        // LONG VALIDATION
        // ------------------------------------------------------------

        private static long readLong(String message) {
            while (true) {
                System.out.print(message);

                if (sc.hasNextLong()) {
                    return sc.nextLong();
                } else {
                    System.out.println("Invalid input! Please enter a valid long integer.");
                    String invalidInput = sc.next();
                    System.out.println("You entered: " + invalidInput);
                }
            }
        }

        // ------------------------------------------------------------
        // FLOAT VALIDATION
        // ------------------------------------------------------------

        private static float readFloat(String message) {
            while (true) {
                System.out.print(message);

                if (sc.hasNextFloat()) {
                    float value = sc.nextFloat();

                    // Scanner's numeric check may accept special values such as NaN.
                    // This extra check accepts only finite float values.
                    if (Float.isFinite(value)) {
                        return value;
                    }

                    System.out.println("Invalid input! NaN and infinity are not accepted.");
                } else {
                    System.out.println("Invalid input! Enter a decimal number, such as 12.5.");
                }

                // Consume the invalid/special token before asking again.
                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }

        // ------------------------------------------------------------
        // DOUBLE VALIDATION
        // ------------------------------------------------------------

        private static double readDouble(String message) {
            while (true) {
                System.out.print(message);

                if (sc.hasNextDouble()) {
                    double value = sc.nextDouble();

                    if (Double.isFinite(value)) {
                        return value;
                    }

                    System.out.println("Invalid input! NaN and infinity are not accepted.");
                } else {
                    System.out.println("Invalid input! Enter a decimal number, such as 99.99.");
                }

                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }

        // ------------------------------------------------------------
        // CHAR VALIDATION
        // ------------------------------------------------------------

        private static char readChar(String message) {
            while (true) {
                System.out.print(message);

                // There is no hasNextChar() method in Scanner.
                // hasNext() checks whether a token exists; next() reads that token.
                if (sc.hasNext()) {
                    String input = sc.next();

                    if (input.length() == 1) {
                        return input.charAt(0);
                    }

                    System.out.println(
                            "Invalid input! Enter exactly one character, such as A or #."
                    );
                }
            }
        }

        // ------------------------------------------------------------
        // BOOLEAN VALIDATION
        // ------------------------------------------------------------

        private static boolean readBoolean(String message) {
            while (true) {
                System.out.print(message);

                // hasNextBoolean() checks for true or false (case-insensitive).
                if (sc.hasNextBoolean()) {
                    return sc.nextBoolean();
                } else {
                    System.out.println("Invalid input! Enter only true or false.");

                    String invalidInput = sc.next();
                    System.out.println("You entered: " + invalidInput);
                }
            }
        }

        // ------------------------------------------------------------
        // STRING VALIDATION
        // ------------------------------------------------------------

        private static String readString(String message) {
            while (true) {
                System.out.print(message);

                // nextLine() reads the complete line, including spaces.
                String input = sc.nextLine().trim();

                if (!input.isEmpty()) {
                    return input;
                }

                System.out.println("Input cannot be empty! Please enter your name.");
            }
        }
    }

    /*
     * IMPORTANT SCANNER METHODS
     *
     * hasNextByte()    : Checks whether the next token is a valid byte.
     * hasNextShort()   : Checks whether the next token is a valid short.
     * hasNextInt()     : Checks whether the next token is a valid int.
     * hasNextLong()    : Checks whether the next token is a valid long.
     * hasNextFloat()   : Checks whether the next token is a valid float.
     * hasNextDouble()  : Checks whether the next token is a valid double.
     * hasNextBoolean() : Checks whether the next token is true or false.
     * hasNext()        : Checks whether another token is available.
     * next()           : Reads the next token.
     * nextLine()       : Reads the complete remaining line.
     *
     * IMPORTANT:
     * 1. hasNext...() checks the next token but does not consume it.
     * 2. next...() reads/consumes the token.
     * 3. If validation fails, call next() to discard the invalid token.
     *    Otherwise, the loop will keep checking the same invalid token.
     * 4. Scanner has no hasNextChar() method. Read a token and check length.
     * 5. nextLine() reads spaces; next() reads only one token.
     *
     * COMPILE:
     *     javac ScannerHasNextValidation.java
     *
     * RUN:
     *     java ScannerHasNextValidation
     */


}
