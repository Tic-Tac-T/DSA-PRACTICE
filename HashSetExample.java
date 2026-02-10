import java.util.HashSet;

class HashSetExample {
  public static void main(String[] args) {
    HashSet<Integer> set = new HashSet<>();
    set.add(6);
    set.add(3);
    set.add(7);
    set.add(1);

    for(Integer i : set){
        System.out.println(i);
    }
  }    
}
