package projectForNumberConversion;

public class Decimal {

		 public static String convertDecimalToBinary(int n) {
		        String bin = "";

		        while (n > 0) {
		            int rem = n%2;
		            bin = rem+bin;

		           n/=2;
		        }
		       
		        return bin; 
		    }
		 
		 public static String convertDecimalToOctal(int dec) {
		        String oct = "";

		        while (dec > 0) {
		            int rem = dec%8;
		            oct = rem+oct;

		           dec/=8;
		        }

		        System.out.println("Octal value = (" + oct + ")₈");
		        return oct;
		    }
		 
		 
	}

