import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Map 的 size() 与 values() 示例
public class MapJob045 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("size-basic");
        Map<String, Integer> basicScores = new LinkedHashMap<>();
        System.out.println("空映射 size = " + basicScores.size());
        basicScores.put("张三", 90);
        basicScores.put("李四", 85);
        basicScores.put("王五", 78);
        System.out.println("放入 3 个键后 size = " + basicScores.size());

        section("size-replace-and-remove");
        Map<String, Integer> scores = new LinkedHashMap<>();
        scores.put("张三", 90);
        scores.put("李四", 85);
        scores.put("王五", 78);
        scores.put("张三", 95);
        System.out.println("覆盖已有键后 size 不变 = " + scores.size());
        scores.remove("李四");
        System.out.println("删除 1 个键后 size = " + scores.size());
        scores.clear();
        System.out.println("clear 后 size = " + scores.size());

        section("values-view-backed");
        Map<String, Integer> stockView = new LinkedHashMap<>();
        stockView.put("苹果", 3);
        stockView.put("香蕉", 5);
        Collection<Integer> view = stockView.values();
        System.out.println("values() 初始内容 = " + view);
        stockView.put("梨", 2);
        System.out.println("put 新键后视图同步 = " + view);
        stockView.put("苹果", 10);
        System.out.println("修改已有值后视图同步 = " + view);
        System.out.println("视图包含 5 = " + view.contains(5));

        section("values-remove");
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("苹果", 3);
        stock.put("香蕉", 5);
        Collection<Integer> values = stock.values();
        boolean removed = values.remove(5);
        System.out.println("values().remove(5) 返回 " + removed + "，映射剩余 = " + stock);
        values.clear();
        System.out.println("values().clear() 后映射 = " + stock + "，size = " + stock.size());

        section("values-duplicates");
        Map<String, Integer> dup = new LinkedHashMap<>();
        dup.put("a", 1);
        dup.put("b", 1);
        dup.put("c", 2);
        List<Integer> list = new ArrayList<>(dup.values());
        System.out.println("值可重复 = " + list + "，size = " + dup.size());

        section("values-add-unsupported");
        Map<String, String> map = new LinkedHashMap<>();
        map.put("x", "一");
        try {
            map.values().add("二");
        } catch (UnsupportedOperationException e) {
            System.out.println("values().add 抛 " + e.getClass().getSimpleName());
        }
        try {
            map.values().addAll(Collections.singletonList("三"));
        } catch (UnsupportedOperationException e) {
            System.out.println("values().addAll 抛 " + e.getClass().getSimpleName());
        }
    }
}
