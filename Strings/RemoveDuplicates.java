public class RemoveDuplicates {
    public static String Duplicates(String str){
        String result ="";
        for(int i=0;i<str.length();i++){
            char Target=str.charAt(i);
            if(result.indexOf(Target)==-1){
                result+=Target;
            }
        }return result;
    }
    public static void main(String args[]){
        String str=("aaabcdaaabcdaaefghiffklm");
        String ans=Duplicates(str);
        System.out.println("Orignal String is: "+ans);
    }
}