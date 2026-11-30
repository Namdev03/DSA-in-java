package Collection;

import java.util.*;

public class ArarrayList {
    public static void main(String[] args) {
     List<String> l1 = new ArrayList<>();
     l1.add("Namdev");
     l1.add("29");
     System.out.println(l1);
     l1.add("60");
     System.out.println(l1);
     l1.remove(0);
     System.out.println(l1);
     List<String> l2 = new ArrayList<>();
     l2.add("hf");
     l2.add("hffd");
     l1.addAll(l2);
     System.out.println(l1);
     List<Integer> l3 = new ArrayList<>();
     l3.add(20);
     l3.add(30);
     l3.add(40);
     l3.add(50);
     System.out.println(l3);
     System.out.println(l3.get(3));
     l3.set(3,70);
     System.out.println(l3);
     System.out.println(l3.contains(70));
     System.out.println(l3.indexOf(30));
     System.out.println("the first eloement of l3 is "+ l3.getFirst());
     System.out.println("the first eloement of l3 is "+ l3.getLast());
     Stack <Integer> st = new Stack<>();
     st.push(30);
     st.push(40);
     st.push(50);
     st.push(60);
    System.out.println(st);
    st.pop();
    System.out.println(st);
    System.out.println(st.peek());
    

     }
}
