import java.util.*;


public class ThreeSumclosest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements:");
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();

        }
        Solution sol = new Solution();
        System.out.println("Enter the target sum:");
        int target = sc.nextInt();
        List<List<Integer>> result = sol.threesum(arr, target);
        System.out.println("Triplet closest to target:");

        for(List<Integer> triplet: result){
            System.out.println(triplet);
        }
        sc.close();
    }

}

class Solution{
    public List<List<Integer>> threesum(int[] arr,int target){
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(arr);
        int closestsum = arr[0] + arr[1] + arr[2];
        List<Integer> closestTriplet = new ArrayList<>();
        for(int i =0;i<arr.length;i++){
            if(i>0 && arr[i]==arr[i-1]) continue;

            int left =i+1;
            int right = arr.length-1;

            while(left<right){
                int sum = arr[i] + arr[left] + arr[right];

                if(Math.abs(sum-target)<Math.abs(closestsum-target)){
                    closestsum = sum;
                    closestTriplet = Arrays.asList(arr[i], arr[left], arr[right]);
                }

                if(sum<target){
                    left++;
                } else if(sum>target) {
                    right--;
                } else{
                    closestTriplet = Arrays.asList(arr[i], arr[left], arr[right]);
                    result.add(closestTriplet);
                    return result;
                }
            }
        }
        result.add(closestTriplet);
        return result;
    }
}