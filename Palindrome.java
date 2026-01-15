import java.util.Scanner;

public class Palindrome{

    private static boolean checkPalindrome(String num) {
        int left = 0;
        int right = num.length() - 1;

        while (left < right) {
            if (num.charAt(left) != num.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int x = sc.nextInt();

        if (x < 0) {
            System.out.println("Not a palindrome");
        } else {
            String num = String.valueOf(x);
            if (checkPalindrome(num)) {
                System.out.println("Palindrome");
            } else {
                System.out.println("Not a palindrome");
            }
        }

        sc.close();
    }
}


// public class Palindrome {

//     private static boolean checkPalindrome(String num) {
//         int left = 0;
//         int right = num.length() - 1;

//         while (left < right) {
//             if (num.charAt(left) != num.charAt(right)) {
//                 return false;
//             }
//             left++;
//             right--;
//         }
//         return true;
//     }

//     public boolean isPalindrome(int x) {
//         if (x < 0) {
//             return false;
//         }
//         String num = String.valueOf(x);
//         return checkPalindrome(num);
//     }

//     //  Required for VS Code / local run
//     public static void main(String[] args) {
//         Palindrome palindrome = new Palindrome();

//         int x = 121;
//         System.out.println(palindrome.isPalindrome(x)); // true

//         int y = -121;
//         System.out.println(palindrome.isPalindrome(y)); // false

//         int z = 10;
//         System.out.println(palindrome.isPalindrome(z)); // false
//     }
// }
