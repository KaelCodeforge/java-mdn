import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * HashMap#values() 的示例：返回的值视图与 map 双向联动，
 * 支持删除（包括通过迭代器删除），不支持 add/addAll。
 */
public class HashMapValuesJob048 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("values-basic");
        Map<String, Integer> map = new HashMap<String, Integer>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("cherry", 3);
        Collection<Integer> values = map.values();
        System.out.println("values().size() -> " + values.size());
        System.out.println("values().contains(2) -> " + values.contains(2));
        List<Integer> sorted = new ArrayList<Integer>(values);
        Collections.sort(sorted);
        System.out.println("排序后的值 -> " + sorted);

        section("values-backed-by-map");
        Map<String, Integer> backed = new HashMap<String, Integer>();
        backed.put("a", 1);
        Collection<Integer> backedValues = backed.values();
        backed.put("b", 2);
        System.out.println("往 map 新增 b 后 values.size() -> " + backedValues.size());
        System.out.println("values.contains(2) -> " + backedValues.contains(2));
        backed.remove("a");
        System.out.println("从 map 删除 a 后 values.contains(1) -> " + backedValues.contains(1));
        System.out.println("values.size() -> " + backedValues.size());

        section("values-remove");
        Map<String, Integer> removable = new HashMap<String, Integer>();
        removable.put("apple", 1);
        removable.put("banana", 2);
        Collection<Integer> removableValues = removable.values();
        boolean removed = removableValues.remove(Integer.valueOf(2));
        System.out.println("values.remove(2) 返回 -> " + removed);
        System.out.println("对应的映射 banana 还在吗 -> " + removable.containsKey("banana"));
        System.out.println("map.size() -> " + removable.size());

        section("values-add-unsupported");
        Map<String, Integer> readOnlyValuesMap = new HashMap<String, Integer>();
        readOnlyValuesMap.put("a", 1);
        Collection<Integer> readOnlyValues = readOnlyValuesMap.values();
        try {
            readOnlyValues.add(99);
        } catch (UnsupportedOperationException ex) {
            System.out.println("values.add(99) -> " + ex.getClass().getSimpleName());
        }
        try {
            readOnlyValues.addAll(Arrays.asList(98, 99));
        } catch (UnsupportedOperationException ex) {
            System.out.println("values.addAll([98, 99]) -> " + ex.getClass().getSimpleName());
        }

        section("values-iterator-remove");
        Map<String, Integer> iterMap = new HashMap<String, Integer>();
        iterMap.put("a", 1);
        iterMap.put("b", 2);
        iterMap.put("c", 3);
        Collection<Integer> iterValues = iterMap.values();
        Iterator<Integer> it = iterValues.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 1) {
                it.remove();
            }
        }
        System.out.println("迭代中删掉奇数对应的映射后 map.size() -> " + iterMap.size());
        System.out.println("剩下的值 -> " + iterValues);

        section("values-clear");
        Map<String, Integer> clearMap = new HashMap<String, Integer>();
        clearMap.put("x", 10);
        clearMap.put("y", 20);
        Collection<Integer> clearValues = clearMap.values();
        clearValues.clear();
        System.out.println("values.clear() 后 map.isEmpty() -> " + clearMap.isEmpty());
        System.out.println("values.isEmpty() -> " + clearValues.isEmpty());
    }
}
