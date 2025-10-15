import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> lista1=new ArrayList<>();
        lista1.add("A");
        lista1.add("B");
        lista1.add("C");
        for(String s:lista1){
            System.out.println(s.hashCode());
        }
        Set<Integer> set1= new TreeSet<>();
        for(int i=1;i<10;i++){
            set1.add(i);
        }
        System.out.println();

        for(Integer i:set1){
            System.out.println(i.hashCode());
        }
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("Andrei", 10);
        map1.put("Alina", 4);
        map1.put("Bob", 5);
        System.out.println(map1);
        List<Object> listaMixta = new ArrayList<>();

        listaMixta.add("Salut");
        listaMixta.add(123);
        listaMixta.add(3.14);
        listaMixta.add(true);
        System.out.println(listaMixta);
    }
}