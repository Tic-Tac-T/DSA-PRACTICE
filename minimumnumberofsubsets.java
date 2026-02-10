import java.util.*;

public class minimumnumberofsubsets {
    public static void main(String[] args) {
        int arr[] = {2,1,4,1,6,5,5,5};
        int res = findminnumberofsetsbetter(arr);
        System.out.println("Minimum number of subsets required: " + res);
    }

    public static int findminnumberofsets(int[] arr){
        int res=0;
        int n = arr.length;
        boolean visited[] = new boolean[n];
        for(int i =0;i<n;i++){
            if(visited[i]){
                continue;
            }
            res++;
            HashSet<Integer> set = new HashSet<>();
            for(int j =i;j<n;j++){
                if(visited[j] || set.contains(arr[j])){
                    continue;
                }
                visited[j] = true;
                set.add(arr[j]);
            }
        }
        return res;
    }

    public static int findminnumberofsetsbetter(int[] arr){
        int maxfreq = 0;
        int n = arr.length;
        HashMap<Integer,Integer> freqmap = new HashMap<>();

        for(int i =0;i<n;i++){
            freqmap.put(arr[i],freqmap.getOrDefault(arr[i], 0)+1);
            maxfreq = Math.max(maxfreq, freqmap.get(arr[i]));
        }
        return maxfreq;
    }

}
