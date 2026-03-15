public class program1 {
    public static void main(String[] args) {
        int num1=4,num2=6;
        System.out.println(lcm(num1, num2)); 
    }
    public static int rev(int num,int c){
        if(num==0) return c;
        return rev(num/10,c*10+num%10);
    }
    public static int lcm(int a,int b){
        return (a*b)/gcd(a,b);
    }
    public static int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
}
