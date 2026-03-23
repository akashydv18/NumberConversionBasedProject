package projectForNumberConversion;

public class Binary {

    public static String convertBinaryToDecimal(String bin) {
        int dec =0;
        int twoMul = 1;

        for (int i = bin.length()-1; i >= 0; i--) {
            int val = bin.charAt(i) -48;

            if (val>1)
                return "Invalid Binary! It should be only 0 or 1";

            dec = dec+val*twoMul;
            twoMul*=2;
        }

        return dec+"";
    }
    
    public static int convertOctalToDecimal(int oct) {
        int dec = 0;
        int eightMul = 1;

        while (oct > 0) {
            int val = oct % 10;

            if (val > 7) {
                System.out.println("Invalid Octal! It should be only 0 to 7");
                return -1;
            }

            dec = dec + val * eightMul;
            eightMul *= 8;
            oct = oct / 10; 
        }

        System.out.println("Decimal value = (" + dec + ")₁₀");
        return dec;
    }

}
