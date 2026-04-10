package assignment1;

public class HardcodedString {

	public static void main(String[] args) {
		
		String fullName = " alice marie johnson ";
		
		String cleaned = fullName.trim();
		
		String[] words = cleaned.split(" ");
		String formattedName = "";
		for(String word : words){
			formattedName += word.substring(0,1).toUpperCase()+word.substring(1).toLowerCase()+ " ";
		}
		formattedName = formattedName.trim();
		System.out.println("Cleaned: "+ formattedName);
		
		int firstSpace = formattedName.indexOf(" ");
		int lastSpace = formattedName.lastIndexOf(" ");
		
		String firstName = formattedName.substring(0,firstSpace);
		String middleName = formattedName.substring(firstSpace + 1 ,lastSpace);
		String lastName = formattedName.substring(lastSpace + 1);
		
		System.out.println("First: "+firstName);
		System.out.println("Middle: "+middleName);
		System.out.println("Last: "+lastName);
		
		String lowerName = formattedName.toLowerCase();
		int vowelCount = 0;
		for(int i = 0 ; i < lowerName.length(); i++) {
			char c = lowerName.charAt(i);
			if(c == 'a' || c == 'e' || c == 'i' || c == '0' || c == 'u') {
				vowelCount++;
			}
		}
		System.out.println("Vowel count: "+vowelCount);
		
		String reversed = "";
		for(int i = formattedName.length() - 1; i >= 0; i--) {
			reversed += formattedName.charAt(i);
		}
		System.out.println("Reversed: "+reversed);
		
		
		
		
		
		
	}
}