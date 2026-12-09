package SlidingWindow;
import java.util.*;

public class LongestSubstringWithoutRepeatingCharater3 {
    public static int lengthOfLongestSubstring(String s) {
        int left=0;
        int maxlen=0;
        Map<Character,Integer> map=new HashMap<>();
        for(int right=0;right<s.length();right++){
            char current = s.charAt(right);
            if(map.containsKey(current) && map.get(current)>=left){
                left=map.get(current)+1;
            }
            map.put(current,right);
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        System.out.println("max substring length is" + lengthOfLongestSubstring(s));
    }
}
