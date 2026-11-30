package Collection;

import java.util.HashMap;
import java.util.Map;

public class Queue {
    public static void main(String[] args) {
    Map<Integer,String> m= new HashMap<>();
    m.put(2, "Namdev");
    m.put(3, "Namdev");
    m.put(4, "Namdev");
    m.put(5, "Namdev");
    System.out.println(m);
    Map<Integer,String> t = new  HashMap<>();
   t.putAll(m);
   System.out.println("T Has map "+t);
    }
}
