public class Main {
    public static void main(String[] args) {
        // Default numbers
        int a = 5;
        int b = 7;

        // If two arguments are provided, try to parse them as integers
        if (args.length == 2) {
            try {
                a = Integer.parseInt(args[0]);
                b = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid input. Using default numbers 5 and 7.");
            }
        } else if (args.length == 1) {
            // If a single argument is provided, treat it as a hex string to convert to ASCII
            String hex = args[0];
            try {
                String ascii = hexToAscii(hex);
                System.out.println("Hex -> ASCII: " + ascii);
                return;
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid hex input: " + e.getMessage());
                return;
            }
        } else {
            System.err.println("Provide either zero arguments to use defaults, one hex string to convert, or two integers to add.");
        }

        int sum = a + b;
        System.out.println("Sum: " + sum);
    }

    /**
     * Convert a hex string to its ASCII representation.
     * Accepts hex strings with or without spaces, uppercase/lowercase.
     * Throws IllegalArgumentException for invalid input.
     */
    public static String hexToAscii(String hex) {
        if (hex == null) throw new IllegalArgumentException("null input");

        // Remove spaces
        String cleaned = hex.replaceAll("\\s+", "");
        if (cleaned.length() == 0) return "";

        if (cleaned.length() % 2 != 0) {
            throw new IllegalArgumentException("hex string must have an even length");
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cleaned.length(); i += 2) {
            String byteHex = cleaned.substring(i, i + 2);
            try {
                int val = Integer.parseInt(byteHex, 16);
                sb.append((char) val);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("invalid hex byte: '" + byteHex + "'");
            }
        }
        return sb.toString();
    }
}