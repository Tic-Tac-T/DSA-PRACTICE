import java.util.*;

public class maxlengthsubarray {

    public static void main(String[] args) {
        int arr[] = {2,8,2,6,-6,3,2};
        int res = findlongestksumsubarray(arr,5);
        System.out.println("Length of longest subarray with sum 5: " + res);
    }





    public static int findlongestksumsubarray(int arr[],int k){
        int maxlength=0,sum=0;
        HashMap<Integer,Integer> mymap = new HashMap<>();
        mymap.put(0,-1);
        for(int i =0;i<arr.length;i++){
            sum+=arr[i];
            int rem =sum-k;
            if(mymap.containsKey(rem)){
                int len = i-mymap.get(rem);
                maxlength = Math.max(maxlength, len);
            }
            if(!mymap.containsKey(sum)){
                mymap.put(sum,i);
            }
        }
        return maxlength;
    }
}
