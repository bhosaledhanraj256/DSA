class StringToArray{
    public static void main(String args[]){
        int[] arr={5,4,6,3,2};
        int len=arr.length;
        double ans=0;
        double result=0;
        for(int i=0;i<len;i++){
            ans=arr[i];
            for(int j=len-1;j>i;j--){
                ans*=10;
            }
            result+=ans;
            
        }
        System.out.println("Ans="+result);
        result+=1;
        System.out.println("After addition="+result);
    }
}