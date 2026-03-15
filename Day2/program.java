import java.util.Arrays;

class program
{
    public static void main(String[] args)
    {
        String str="218765345678905671888198902293029032932322";
        String a="";
         String b="";
        long start=System.currentTimeMillis();
        for(int i=str.length()-1;i>0;i--)
        {
            int numl=str.charAt(i)-'0';
            int numl2=str.charAt(i-1)-'0';
           
            if(numl<=numl2)
            {
                 continue;
            }
            else{
                a=str.substring(i,str.length());
                b=str.substring(0,i);
                break;
            }
        }
        int val=b.charAt(b.length()-1)-'0'; 
       
        int temp=Integer.MAX_VALUE;
        int j=-1;
        for(int i=0;i<a.length();i++)
        {
            // int n=a.charAt(i)-'0';
            int n = Integer.parseInt(String.valueOf(a.charAt(i)));
            if(n<temp&&n>val)
            {
                temp=n;
                j=i;
            }
        }
        char[] ch=a.toCharArray();
        char[] ch2=b.toCharArray();
        ch2[ch2.length-1]=(char)(temp+'0');
      
        ch[j]=(char)(val+'0');
      
        Arrays.sort(ch);
        String res=new String(ch2)+new String(ch);
        System.err.println(res);

        long exist=System.currentTimeMillis();
        System.out.println("Time taken: "+(exist-start)/1000.0+"ms");

    }
}