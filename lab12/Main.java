import java.util.Scanner;

class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Мәтін енгізіңіз: ");
        String str = sc.nextLine().toLowerCase();

        int vowel = 0, consonant = 0;
        String vowels = "aeiouәөіүұыао";

        for (char c : str.toCharArray()) {
            if (Character.isLetter(c)) {
                if (vowels.indexOf(c) != -1) vowel++;
                else consonant++;
            }
        }

        System.out.println("Дауысты: " + vowel);
        System.out.println("Дауыссыз: " + consonant);
    }
}