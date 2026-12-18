import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Spliterator;

/** LinkedHashSet：插入顺序、构造器与 spliterator */
public class LinkedHashSetJob096 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        LinkedHashSet<String> ordered = new LinkedHashSet<String>();
        ordered.add("banana");
        ordered.add("apple");
        ordered.add("cherry");
        System.out.println("插入顺序: " + ordered);
        ordered.add("banana");
        System.out.println("重复 add 不改变顺序: " + ordered);
        LinkedHashSet<String> copy = new LinkedHashSet<String>(ordered);
        System.out.println("复制后顺序不变: " + copy);

        section("constructors-default");
        LinkedHashSet<String> empty = new LinkedHashSet<String>();
        System.out.println("默认构造 size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
        empty.add("x");
        empty.add("y");
        System.out.println("添加后: " + empty);

        section("constructors-capacity");
        LinkedHashSet<String> sized = new LinkedHashSet<String>(32);
        System.out.println("指定容量 32 的 size=" + sized.size());
        sized.add("a");
        sized.add("b");
        System.out.println("添加后: " + sized);
        try {
            new LinkedHashSet<String>(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("容量为负: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("constructors-load-factor");
        LinkedHashSet<String> tuned = new LinkedHashSet<String>(16, 0.5f);
        tuned.add("k");
        tuned.add("v");
        System.out.println("指定负载因子后: " + tuned);
        try {
            new LinkedHashSet<String>(16, 0f);
        } catch (IllegalArgumentException e) {
            System.out.println("负载因子为 0: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new LinkedHashSet<String>(16, -0.5f);
        } catch (IllegalArgumentException e) {
            System.out.println("负载因子为负: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("constructors-collection");
        List<String> source = Arrays.asList("z", "a", "m", "a");
        LinkedHashSet<String> fromCollection = new LinkedHashSet<String>(source);
        System.out.println("从集合复制（去重并保持首次出现顺序）: " + fromCollection);
        try {
            new LinkedHashSet<String>((Collection<String>) null);
        } catch (NullPointerException e) {
            System.out.println("集合为 null: " + e.getClass().getSimpleName());
        }

        section("spliterator-ordered");
        LinkedHashSet<String> set = new LinkedHashSet<String>(Arrays.asList("c", "a", "b"));
        Spliterator<String> sp = set.spliterator();
        System.out.println("ORDERED=" + sp.hasCharacteristics(Spliterator.ORDERED)
                + "，DISTINCT=" + sp.hasCharacteristics(Spliterator.DISTINCT));
        System.out.println("SIZED=" + sp.hasCharacteristics(Spliterator.SIZED)
                + "，SUBSIZED=" + sp.hasCharacteristics(Spliterator.SUBSIZED));
        System.out.println("estimateSize=" + sp.estimateSize());
        List<String> seen = new ArrayList<String>();
        sp.forEachRemaining(seen::add);
        System.out.println("遍历顺序: " + seen);

        section("spliterator-empty");
        LinkedHashSet<String> emptySet = new LinkedHashSet<String>();
        Spliterator<String> emptySp = emptySet.spliterator();
        System.out.println("空集合 estimateSize=" + emptySp.estimateSize());
        System.out.println("空集合 tryAdvance=" + emptySp.tryAdvance(s -> { }));

        section("spliterator-late-binding");
        LinkedHashSet<String> late = new LinkedHashSet<String>();
        late.add("a");
        Spliterator<String> lateSp = late.spliterator();
        late.add("b");
        System.out.println("创建后 add 的 b，estimateSize=" + lateSp.estimateSize());
        List<String> lateSeen = new ArrayList<String>();
        lateSp.forEachRemaining(lateSeen::add);
        System.out.println("遍历结果包含后来添加的 b: " + lateSeen);

        section("spliterator-fail-fast");
        LinkedHashSet<String> failSet = new LinkedHashSet<String>(Arrays.asList("a", "b"));
        Spliterator<String> failSp = failSet.spliterator();
        StringBuilder first = new StringBuilder();
        failSp.tryAdvance(first::append);
        failSet.add("c");
        try {
            failSp.forEachRemaining(s -> { });
        } catch (ConcurrentModificationException e) {
            System.out.println("已取出 " + first + " 后修改集合，再遍历抛出: " + e.getClass().getSimpleName());
        }
    }
}
