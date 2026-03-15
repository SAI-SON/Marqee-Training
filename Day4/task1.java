import java.util.*;
public class task1 {
    public static void main(String args[]){
        String pattern="abc";
        String str="cbaeabcaacb";
        int pattern_size=pattern.length();
        int str_size=str.length();
        List<Integer>list=new ArrayList<>();
        int pattern_arr[]=new int[26];
        int str_arr[]=new int[26];
        for(int i=0;i<pattern_size;i++){
            pattern_arr[pattern.charAt(i)-'a']++;
            str_arr[str.charAt(i)-'a']++;
        }
        // int arr_idx=0;
    
        if(Arrays.equals(pattern_arr, str_arr))
            list.add(0);
        int con=str_size-pattern_size;
        for(int idx=1;idx<=con;idx++){
            str_arr[str.charAt(idx-1)-'a']--;
            str_arr[str.charAt(pattern_size+idx-1)-'a']++;
            if(Arrays.equals(str_arr, pattern_arr)){
                list.add(idx);
            }
        }
        System.out.println(list);
    }
}
