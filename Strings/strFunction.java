public class strFunction {
    public static void main(String args[]){

        String sc="   Dhanu   ";
        System.out.println(sc);
        System.out.println(sc.toUpperCase());
        System.out.println(sc.toLowerCase());
        System.out.println(sc.trim());
        System.out.println(sc.length());
        System.out.println(sc.charAt(4));
        System.out.println(sc.substring(4,6));
        System.out.println(sc.substring(7));
        System.out.println(sc.replace('u', 'a'));
        System.out.println(sc.replace("u","raj❤️"));
        System.out.println(sc.startsWith("   "));
        System.out.println(sc.endsWith("   "));
        System.out.println(sc.indexOf("D"));//returns the first occrance
        String ModifiedName = "Dhanraj";
        System.out.println(ModifiedName.indexOf("a",4) );//start searching from index 4
        System.out.println(ModifiedName.lastIndexOf("a",4));//Last occrance find and returns the index
        // from index 4 means that check the target up to 4th index
        System.out.println(ModifiedName.equals("Dhanraj"));//check the string is equal to given string then true
        System.out.println(ModifiedName.equalsIgnoreCase("dhanraj"));//it ignors the uppercase and lower case
        System.out.println("this is used for double court \" \" tab also \t .");
        String a = "Java";
        String b = "Programming";
        String c = a + " " + b;
        
    }
}
