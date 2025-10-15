import java.util.Scanner;
public class vowel {
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		String choice;
		String isContinue;
		char c;
		int vowelLettersNo;
		int consonantLettersNo;
		int wordsNo;

		do{
			System.out.print("Enter a sentence: ");
			choice = in.nextLine().toLowerCase();
			vowelLettersNo = 0;
			consonantLettersNo = 0;
			wordsNo = 1;
			
			for(int i=0; i < choice.length(); i++){
				c  = choice.charAt(i);
				switch(c){
				case'a':
				case'e':
				case'o':
				case'i':
				case'u':
					vowelLettersNo++;
					break;
				case' ':
					wordsNo++;
					break;
				default:
					consonantLettersNo++;
					break;
				}
			}
			System.out.println("\n\nNumber of vowel Letters: " + vowelLettersNo);
			System.out.println("Number of consonant Letters: " + consonantLettersNo);
			System.out.println("Number of Words: " + wordsNo);
			
			
			
			
			System.out.print("do you want to continue (enter: y or yes): ");
			isContinue = in.next().toLowerCase();
			in.nextLine();
			
		}while(isContinue.equals("y") || isContinue.equals("yes"));
		System.out.println("GoodBye!");
	}
}
