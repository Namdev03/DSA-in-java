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
     }
}
