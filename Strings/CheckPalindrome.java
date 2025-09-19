public class CheckPalindrome {
    public static int checking(String str){
        int last = str.length() - 1;
        int i = 0;
        while (i < last) {
            if (str.charAt(i) != str.charAt(last)) {
                return 0; // mismatch found
            }
            i++;
            last--;
        }
        return 1; // all characters matched
    }
    public static void main(String args[]){
        String str = "Dhanraj";
        int ans = checking(str);
        if(ans != 1){
            System.out.println("Not a palindrome");
        }
        else{
            System.out.println("Yes, it is a palindrome");
        }
    }
}
