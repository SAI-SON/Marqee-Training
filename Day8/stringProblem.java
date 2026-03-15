public class stringProblem {
    public static void main(String[] args) {
        int arr[]=new int[26];
        String wrd="owoztneoer";
        for(int i=0;i<wrd.length();i++){
            char ch=wrd.charAt(i);
            arr[ch-'a']++;
        }
        String str[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
        String ans="";
        String ansInNumber="";
        boolean flag=false;
        for(int i=0;i<str.length;i++){
            String s=str[i];
            for(int j=0;j<s.length();j++){
                char ch=s.charAt(j);
                if(arr[ch-'a']!=0){
                arr[ch-'a']--;
                flag=true;
                }
                else{
                    flag=false;
                    int k=0;
                    while(k<s.length()){
                        char ch1=s.charAt(k);
                        arr[ch1-'a']++;
                        k++;
                    }
                    break;
                }
            }
            if(flag){
                ans+=str[i]+" ";
            }
        }
        System.out.println(ans);
    }
}
