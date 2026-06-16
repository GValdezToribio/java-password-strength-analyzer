package cybersecurity;

import java.util.Scanner;

public class PasswordStrengthAnalyzer {

   public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       System.out.println("=================================");
       System.out.println(" Java Password Strength Analyzer ");
       System.out.println("=================================");
       System.out.print("Enter a password to analyze: ");

       String password = input.nextLine();

       // Compute flags once to avoid redundant calls
       boolean upper    = hasUppercase(password);
       boolean lower    = hasLowercase(password);
       boolean number   = hasNumber(password);
       boolean special  = hasSpecialCharacter(password);
       boolean common   = isCommonPassword(password);
       boolean repeated = hasRepeatedCharacters(password);

       int score = calculateScore(password, upper, lower, number, special, common, repeated);
       String strength = getStrength(score);

       System.out.println("\nPassword Analysis:");
       System.out.println("------------------");
       System.out.println("Length              : " + password.length());
       System.out.println("Contains uppercase  : " + upper);
       System.out.println("Contains lowercase  : " + lower);
       System.out.println("Contains number     : " + number);
       System.out.println("Contains special    : " + special);
       System.out.println("Common password     : " + common);
       System.out.println("Repeated characters : " + repeated);

       System.out.println("\nScore: " + score + "/6");
       System.out.println("Strength: " + strength);

       System.out.println("\nRecommendation:");
       printRecommendation(password, score, upper, lower, number, special, common, repeated);

       input.close();
   }

   public static int calculateScore(String password,
                                    boolean upper, boolean lower,
                                    boolean number, boolean special,
                                    boolean common, boolean repeated) {
       int score = 0;

       if (password.length() >= 12) score++;
       if (upper)                    score++;
       if (lower)                    score++;
       if (number)                   score++;
       if (special)                  score++;
       if (!common && !repeated)     score++;

       return score;
   }

   public static boolean hasUppercase(String password) {
       for (char ch : password.toCharArray()) {
           if (Character.isUpperCase(ch)) return true;
       }
       return false;
   }

   public static boolean hasLowercase(String password) {
       for (char ch : password.toCharArray()) {
           if (Character.isLowerCase(ch)) return true;
       }
       return false;
   }

   public static boolean hasNumber(String password) {
       for (char ch : password.toCharArray()) {
           if (Character.isDigit(ch)) return true;
       }
       return false;
   }

   public static boolean hasSpecialCharacter(String password) {
       // FIX: added backslash to the set of recognised special characters
       String specialCharacters = "!@#$%^&*()-_=+[]{};:',.<>?/|`~\\";

       for (char ch : password.toCharArray()) {
           if (specialCharacters.indexOf(ch) != -1) return true;
       }
       return false;
   }

   public static boolean isCommonPassword(String password) {
       String lowerPassword = password.toLowerCase();

       String[] commonPasswords = {
           "password", "password123", "123456", "123456789",
           "qwerty", "abc123", "admin", "letmein", "welcome", "iloveyou"
       };

       for (String common : commonPasswords) {
           if (lowerPassword.equals(common)) return true;
       }
       return false;
   }

   public static boolean hasRepeatedCharacters(String password) {
       for (int i = 0; i < password.length() - 2; i++) {
           if (password.charAt(i) == password.charAt(i + 1) &&
               password.charAt(i + 1) == password.charAt(i + 2)) {
               return true;
           }
       }
       return false;
   }

   public static String getStrength(int score) {
       // FIX: threshold adjusted so 5-6 → Strong, 3-4 → Medium, 0-2 → Weak
       if (score <= 2) return "Weak";
       if (score <= 4) return "Medium";
       return "Strong";
   }

   public static void printRecommendation(String password, int score,
                                          boolean upper, boolean lower,
                                          boolean number, boolean special,
                                          boolean common, boolean repeated) {
       if (score == 6) {
           System.out.println("Great password! It follows strong basic security rules.");
           return;
       }

       if (password.length() < 12)
           System.out.println("- Use at least 12 characters.");
       if (!upper)
           System.out.println("- Add at least one uppercase letter.");
       if (!lower)
           System.out.println("- Add at least one lowercase letter.");
       if (!number)
           System.out.println("- Add at least one number.");
       if (!special)
           System.out.println("- Add at least one special character (e.g. !@#$%).");
       if (common)
           System.out.println("- Avoid common passwords like 'password123' or '123456'.");
       if (repeated)
           System.out.println("- Avoid repeated characters like 'aaa' or '111'.");
   }
}
