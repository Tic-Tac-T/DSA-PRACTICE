import java.util.*;
public class subarray {
    

    public static void main(String[] args) {
        int arr[] = {2,8,2,6,-6,3,2};
        // boolean found = checkksumsubarray(arr,5);
        // System.out.println("Subarray with given sum exists: " + found);

        ArrayList<Integer> res = findksumsubarray(arr,5);
        if(res.get(0)==-1){
            System.out.println("No subarray found");
        } else{
            System.out.println("Subarray found from index " + res.get(0) + " to " + res.get(1));
        }
    }


    public static boolean checkksumsubarray(int arr[],int k){
        HashSet<Integer> myset = new HashSet<>();
        myset.add(0); // x=k
        int sum =0;
        for(int i =0;i<arr.length;i++){
            sum+=arr[i];
            int rem = sum-k;
            if(myset.contains(rem)){
                return true;
            }
            myset.add(sum);
        }
        return false;
    }

    public static ArrayList<Integer> findksumsubarray(int arr[], int k){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-1);  // no answer case
        HashMap<Integer,Integer> mymap = new HashMap<>();
        mymap.put(0,-1); // x=k
        int sum =0;

        for(int i =0;i<arr.length;i++){
            sum+=arr[i];
            int rem = sum-k;
            if(mymap.containsKey(rem)){
                int startingindex = mymap.get(rem)+1;
                list.set(0, startingindex);
                list.add(i);
                return list;
            }
            mymap.put(sum,i); 
        }
        return list;
    }
}
