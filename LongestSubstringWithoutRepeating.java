public class LongestSubstringWithoutRepeating{

    public static int lengthOfLongestSubstring(String s){
        int[] freq = new int[256]; // Assuming ASCII characters

        int left =0;
        int maxlen =0;

        for(int right =0;right<s.length();right++){

            char ch = s.charAt(right);
            freq[ch]++;

            while(freq[ch]>1){
                freq[s.charAt(left)]--;
                left++;
            }

            maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
    public static void main(String[] args){
        String s = "abcabcba";
        System.out.println("Length of longest substring without repeating characters: " + lengthOfLongestSubstring(s));
    }
            
    }
