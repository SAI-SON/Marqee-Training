class problem2{
    public static void main(String[] args) {
        int num = 5271;//find 21
        int mm=0;
        while(num > 99){
            int n=num;
            int numberfind=0;
            while(n!=0){
            int dightlength= (int)Math.floor( Math.log10(n) ) + 1;
            int mul=(int)Math.pow(10,dightlength-1);

            int firstdigit=n%mul;
            // numberfind+=firstdigit*mul;
            // mul/=10;
            int secDigit=n%(mul/10);
            
            // int lastDigit=n%10;
            // int secLastDigit=n%100;
            // int diff=Math.abs(lastDigit-secLastDigit);
            // numberfind=diff*mul;
            // n/=10;

            }
            System.out.println(numberfind);
        }
    }
}