public class FindFrequency {
    public static void frequency(String str){
        for(int i= 0;i<str.length(); i++){
            int a=0;
            for(int j=0; j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    a++;
                }
            }
System.out.println("The element at index: "+i+". "+str.charAt(i)+" is: "+a+" Times.");

        }
        
    }
    public static void main(String args[]){
        String str = ("Dhanraj Bhosale");
         frequency(str);
    }
}
