package part2_string_manipulation;

public class StringHelper {
    static void main(String[] args) {
        StringHelper helper = new StringHelper();
        String string = "Car is Racing";
        String testText = "Race car";
        String sample = "The Cat and other cat sat n the mat.";

        int st = helper.countVowels("Hello World");
        System.out.println("vowel count: "+st);

        System.out.println("Reverse string is: "+helper.reverseString("Java"));

        System.out.println("Is 'Race car' a  palindrom? "+helper.isPalindrome(testText));

        System.out.println("String occurrence: "+helper.countOccur(sample,"cat"));

    }

    public int countVowels(String s){
        int count = 0;
        String vowels = "aeiouAEIOU";

        for (int i = 0; i < s.length() ; i++) {
            char c = s.charAt(i);
            if(vowels.indexOf(c) != -1){
                count++;
            }
        }
        return count;
    }

    public String reverseString(String s){
        String reversed = "";

        for (int i = s.length()-1; i >= 0 ; i--) {
            reversed += s.charAt(i);
        }
        return reversed;
    }

    public boolean isPalindrome(String s){
        String cleaned = s.replace(" ","").toLowerCase();
        String reversed = reverseString(cleaned);
        return cleaned.equals(reversed);
    }

    public int countOccur(String text,String word){
        if(word == null || word.isEmpty()) return 0;

        int count = 0;
        int index = 0;

        while((index = text.indexOf(word,index)) != -1){
            count++;
            index += word.length();
        }
        return  count;
    }
}
