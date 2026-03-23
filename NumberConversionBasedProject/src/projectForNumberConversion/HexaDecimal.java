package projectForNumberConversion;

public class HexaDecimal {

	 public static String convertDecimalToHexaDecimal(int n) {

	        String s = "0123456789abcdef";
	        String hex = "";

	        while (n > 0) {
	            int rem = n % 16;
	            hex = s.charAt(rem) + hex;
	            n /= 16;
	        }

	        return hex;
	    }
	 
	 
	 public static int convertHexaDecimalToDecimal(String s) {

	        int dec = 0;
	        int mul = 1;
	        int val;

	        for (int i = s.length() - 1; i >= 0; i--) {
	            char c = s.charAt(i);

	            if (c >= '0' && c <= '9') {
	                val = c - '0';

	            } else if (c >= 'A' && c <= 'F') {
	                val = c - 'A' + 10;

	            } else if (c >= 'a' && c <= 'f') {
	                val = c - 'a' + 10;

	            } else {
	                System.out.println("Invalid Hexadecimal number");
	                return -1;
	            }

	            dec = dec + val * mul;
	            mul = mul * 16;
	        }

	        System.out.println("Decimal value = (" + dec + ")₁₀");
	        return dec;
	    }
}
