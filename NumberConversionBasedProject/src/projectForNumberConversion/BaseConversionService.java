package projectForNumberConversion;
import java.util.Scanner;

public class BaseConversionService {

    public static boolean doYouWantToRepeat() {
        Scanner sc = new Scanner(System.in);
        System.out.print("To Continue Enter (yes/no): ");
        String input = sc.next();

        return input.equalsIgnoreCase("yes");
    }


	 public static void selectNumber() {
		  Scanner sc=new Scanner(System.in);
		  System.out.println("Press 1==>For Convert Decimal Number to Binary Number");
		  System.out.println("Press 2==>For Convert Binary Number to Decimal Number");
		  System.out.println("Press 3==>For Convert Decimal Number to Octal Number");
		  System.out.println("Press 4==>For Convert Octal Number to Decimal Number");
		  System.out.println("Press 5==>For Convert Decimal Number to HexaDecimal Number");
		  System.out.println("Press 6==>For Convert HexaDecimal Number to Decimal Number");
		  
		  int choice=sc.nextInt();
		  
		  switch(choice) {
		  case 1:
			  System.out.println("You have selected Decimal Number to Binary Number ");
			  System.out.println("Enter the number: ");
			  int n=sc.nextInt();
			  
			  String bin = Decimal.convertDecimalToBinary(n);
			  System.out.println("Binary value = (" + bin + ")₂");
	          break;
	       
		  case 2:
			  System.out.println("You have selected Binary Number to Decimal Number ");
			  System.out.println("Enter the number: ");
			  String s=sc.next();
			  
			  String result = Binary.convertBinaryToDecimal(s);
			  System.out.println("Decimal value = (" + result + ")₁₀");
		      break;
		      
		  case 3:
			  System.out.println("You have selected Decimal number to Octal number ");
			  System.out.println("Enter the number: ");
			  int x=sc.nextInt();
			  
			  Decimal.convertDecimalToOctal(x);
			  break;
		
		  case 4:
			  System.out.println("You have selected Octal number to Decimal number ");
			  System.out.println("Enter the number: ");
			  int y=sc.nextInt();
			  
			  Binary.convertOctalToDecimal(y);
			  break;
			 
		  case 5:
			  System.out.println("You have selected Decimal number to HexaDecimal number ");
			  System.out.println("Enter the number: ");
			  int p=sc.nextInt();
			  
			  String hex = HexaDecimal.convertDecimalToHexaDecimal(p);
			  System.out.println("Hexadecimal value = (" + hex + ")₁₆");
		      break;
		      
		  case 6:
			  System.out.println("You have selected HexaDecimal number to Decimal number ");
			  System.out.println("Enter the number: ");
			  String st=sc.next();
			  
			  HexaDecimal.convertHexaDecimalToDecimal(st);
			  break;
			
		      default :
		    	  System.out.println("Invalid choice! Please select between 1 to 6");
		  }
	  }
}
