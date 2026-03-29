import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * 
 * 
 * Collections is an interface
 * There are several builtin methods that implenent the Collection
 * 
 * Collection extends the Iterable interface.
 */

class StudentCol implements Comparable<StudentCol> {
    public int age;
    public String name;

    StudentCol(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

    @Override
    public int compareTo(StudentCol o) {
        return this.age < o.age ? -1 : 1;
    }

}

public class CollectionsJava {

    public static void main(String[] args) {

        // Collection c = new Collection<E>() {
        // // So any methods to implement.
        // };

        // For Lists we have ArrayList and LinkedList.
        ArrayList<Integer> al = new ArrayList<Integer>();

        al.add(1);
        al.add(4);
        al.add(5);

        StudentCol s = new StudentCol(10, "Bose");
        System.out.println(al.contains(s));

        // ArrayList implements the iterator
        System.out.println(al);

        // We can sort using the Collections which is a utility method as well.
        Collections.sort(al);

        // Sort requires a comparator.
        Comparator<Integer> comp = new Comparator<>() {

            public int compare(Integer a, Integer b) {
                return 1;
            }
        };

        // Use either sort or the shorter version.
        al.sort((a, b) -> a < b ? -1 : 1);

        // We can create classes of our own types For eg: Student

        ArrayList<StudentCol> students = new ArrayList<>();

        students.add(new StudentCol(23, "Hello"));
        students.add(new StudentCol(12, "Hola"));
        students.add(new StudentCol(67, "People"));

        // Lets sort it. Based on age.
        // We can do this in 2 way.
        // Either write the Comparator.
        // Or make the Student class comparable.
        Collections.sort(students);
        Collections.sort(students, (StudentCol a, StudentCol b) -> a.age > b.age ? -1 : 1);

        // Lets learn about Sets.

        HashSet<StudentCol> hs = new HashSet<>();

        StudentCol s1 = new StudentCol(47, "Hola Amigos 1");
        StudentCol s2 = new StudentCol(89, "Hola Amigos 2");
        StudentCol s3 = new StudentCol(45, "Hola Amigos 3");
        StudentCol s4 = new StudentCol(0, "Hola Amigos 4");
        StudentCol s5 = new StudentCol(0, "Hola Amigos 5");
        hs.add(s1);
        hs.add(s1);
        hs.add(s2);
        hs.add(s3);
        hs.add(s4);
        hs.add(s5);

        System.out.println("The set is " + hs);

        // If we need insertion order then use the LinkedHashSet
        LinkedHashSet<StudentCol> lhs = new LinkedHashSet<>();
        lhs.add(s1);
        lhs.add(s1);
        lhs.add(s2);
        lhs.add(s3);
        lhs.add(s4);
        lhs.add(s5);

        System.out.println("The Linked hash set is " + lhs);

        // If we need sorted sets then - use the TreeSet
        TreeSet<StudentCol> ts = new TreeSet<>((StudentCol a, StudentCol b) -> a.age > b.age ? 1 : -1);
        ts.add(s1);
        ts.add(s3);
        ts.add(s2);
        System.out.println("The Tree set is " + ts);

        // --------------------------------------------------------------------------------------------

        // If we want key value pair then use the HashMap
        HashMap<String, StudentCol> hm = new HashMap<>();
        hm.put("Joker", s1);
        hm.put("Joker 2", s2);
        hm.put("Joker 3", s3);

        System.out.println("The HashMap is " + hm);

        // If we want them to be in the inserted order, use the LinkedHashMap

        LinkedHashMap<String, StudentCol> lhm = new LinkedHashMap<>();
        lhm.put("Joker", s1);
        lhm.put("Joker 2", s2);
        lhm.put("Joker 3", s3);

        System.out.println("The Linked Hash Map " + lhm);

        // Sometimes we might need to have sorted things by the Key
        TreeMap<String, StudentCol> tm = new TreeMap<>((String a, String b)-> -1);
        tm.put("c", s2);
        tm.put("b", s3);
        tm.put("a", s1);
        System.out.println("The Tree Map is " + tm);

    }

}
