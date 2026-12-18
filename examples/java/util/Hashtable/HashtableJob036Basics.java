import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Hashtable;
import java.util.TreeSet;

public class HashtableJob036Basics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        Hashtable<String, Integer> numbers = new Hashtable<String, Integer>();
        numbers.put("one", 1);
        numbers.put("two", 2);
        numbers.put("three", 3);
        Integer n = numbers.get("two");
        System.out.println("numbers.get(\"two\") -> " + n);
        System.out.println("numbers.containsKey(\"one\") -> " + numbers.containsKey("one"));
        System.out.println("numbers.containsKey(\"four\") -> " + numbers.containsKey("four"));
        System.out.println("numbers.size() -> " + numbers.size());
        try {
            numbers.put("four", null);
        } catch (NullPointerException ex) {
            System.out.println("put(\"four\", null) -> " + ex.getClass().getName());
        }
        try {
            numbers.get(null);
        } catch (NullPointerException ex) {
            System.out.println("get(null) -> " + ex.getClass().getName());
        }
        Method put = Hashtable.class.getMethod("put", Object.class, Object.class);
        System.out.println("Hashtable.put 带 synchronized -> " + Modifier.isSynchronized(put.getModifiers()));

        section("class-views");
        Hashtable<String, Integer> table = new Hashtable<String, Integer>();
        table.put("b", 2);
        table.put("a", 1);
        table.put("c", 3);
        System.out.println("keySet 按字母排序后 -> " + new TreeSet<String>(table.keySet()));
        System.out.println("entrySet 大小 -> " + table.entrySet().size());
        table.keySet().remove("b");
        System.out.println("从 keySet 删除 \"b\" 后 table.containsKey(\"b\") -> " + table.containsKey("b"));
        System.out.println("删除后 size() -> " + table.size());
    }
}
