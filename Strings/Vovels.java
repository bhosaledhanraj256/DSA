public class Vovels {
    public static int checking(String str){
        int len=str.length()-1;
        int j=0;
        int k=0;
        int i=0;
        while(i<len){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){
                j++;
                i++;
            }else{
                i++;
            }
        }return j;
    }
    public static void main(String args[]){
        String str=("DhnarajBhimraoBhosale");
        int ans=checking(str);
        int k=str.length()-1-ans;
        System.out.println("vovels are:"+ans+" and Other charactors are: "+k);
    }
}
