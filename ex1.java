public class ex1 {

    public static int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        int multiplication= fact(n-1);
        int result = n* multiplication;
        return result;
    }
    public static void main(String args[]){
        int ans= fact(4);
        System.out.println(ans);
    }
}