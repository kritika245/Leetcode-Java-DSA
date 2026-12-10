package SlidingWindow;

import java.util.*;

public class FruitsIntoBaskets904 {
        public static int totalFruit(int[] fruits) {
            HashMap<Integer,Integer> mpp = new HashMap<>();
            int left=0;
            int maxlen=0;
            for(int right=0;right<fruits.length;right++){
                mpp.put(fruits[right],mpp.getOrDefault(fruits[right],0)+1);
                while(mpp.size()>2){
                    int fruit=fruits[left];
                    mpp.put(fruit,mpp.get(fruit)-1);
                    if(mpp.get(fruit)==0){
                        mpp.remove(fruit);
                    }
                    left++;
                }
                if(mpp.size()<=2){
                    maxlen=Math.max(maxlen,right-left+1);
                }
            }
            return maxlen;
        }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int[] fruits=new int[n];
            for(int i=0;i<n;i++){
                fruits[i]=sc.nextInt();
            }
            System.out.println(totalFruit(fruits));
        }
    }

