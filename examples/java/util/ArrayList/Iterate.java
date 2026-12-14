import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/** 遍历、视图、容量与排序：iterator / listIterator / forEach / spliterator / sort /
 *  replaceAll / subList / toArray / clone / ensureCapacity / trimToSize */
public class Iterate {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        section("iterator");
        ArrayList<String> list = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
        Iterator<String> it = list.iterator();
        StringBuilder picked = new StringBuilder();
        while (it.hasNext()) {
            picked.append(it.next());
        }
        System.out.println("依次取到: " + picked + "，取完 hasNext: " + it.hasNext());

        section("list-iterator");
        ArrayList<String> back = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> cursor = back.listIterator(back.size());
        StringBuilder backwards = new StringBuilder();
        while (cursor.hasPrevious()) {
            backwards.append(cursor.previous());
        }
        System.out.println("从尾部往前取: " + backwards);

        section("list-iterator-from");
        ArrayList<String> editable = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> at1 = editable.listIterator(1);
        System.out.println("从下标 1 开始 next(): " + at1.next());
        at1.set("乙（改）");
        System.out.println("用 set 就地改: " + editable);
        at1.add("新增");
        System.out.println("用 add 插到光标前: " + editable);

        section("for-each");
        ArrayList<String> fruits = new ArrayList<String>(Arrays.asList("苹果", "香蕉"));
        final StringBuilder seen = new StringBuilder();
        fruits.forEach(f -> seen.append(f).append(" "));
        System.out.println("forEach 依次收到: " + seen.toString().trim());

        section("spliterator");
        ArrayList<Integer> nums = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
        Spliterator<Integer> sp = nums.spliterator();
        System.out.println("estimatedSize: " + sp.estimateSize());
        Spliterator<Integer> half = sp.trySplit();
        System.out.println("切一半后本片大小: " + sp.estimateSize() + "，另一半: " + half.estimateSize());
        System.out.println("用流传给并行流也能用: " + nums.stream().mapToInt(Integer::intValue).sum());

        section("sort");
        ArrayList<String> names = new ArrayList<String>(Arrays.asList("ccc", "a", "bb"));
        names.sort(Comparator.comparingInt(String::length));
        System.out.println("按长度排: " + names);
        ArrayList<Integer> natural = new ArrayList<Integer>(Arrays.asList(3, 1, 2));
        natural.sort(null);
        System.out.println("传 null = 自然顺序: " + natural);

        section("replace-all");
        ArrayList<String> lower = new ArrayList<String>(Arrays.asList("a", "b"));
        lower.replaceAll(s -> s.toUpperCase());
        System.out.println("全部转大写: " + lower);

        section("sub-list");
        ArrayList<String> all = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
        List<String> view = all.subList(1, 3);
        System.out.println("subList(1, 3) = " + view);
        view.set(0, "B");
        System.out.println("改视图，原 list 跟着变: " + all);
        view.clear();
        System.out.println("清空视图 = 删掉原 list 这一段: " + all);

        section("to-array");
        ArrayList<String> words = new ArrayList<String>(Arrays.asList("a", "b"));
        Object[] objs = words.toArray();
        System.out.println("得到 " + objs.getClass().getSimpleName() + "，内容 " + Arrays.toString(objs));

        section("to-array-typed");
        ArrayList<String> typedWords = new ArrayList<String>(Arrays.asList("a", "b"));
        String[] typed = typedWords.toArray(new String[0]);
        System.out.println("指定类型: " + typed.getClass().getSimpleName() + "，长度 " + typed.length);
        String[] bigger = new String[5];
        String[] filled = typedWords.toArray(bigger);
        System.out.println("给大数组会复用并补 null: " + Arrays.toString(filled));
        System.out.println("返回值就是传进去的那个数组: " + (filled == bigger));

        section("clone");
        ArrayList<String> origin = new ArrayList<String>(Arrays.asList("a", "b"));
        ArrayList<String> copy = (ArrayList<String>) origin.clone();
        copy.add("c");
        System.out.println("克隆体加了 c: " + copy);
        System.out.println("原来那个没变: " + origin);

        section("ensure-capacity");
        ArrayList<Integer> planned = new ArrayList<Integer>();
        planned.ensureCapacity(1000);
        for (int i = 0; i < 1000; i++) {
            planned.add(i);
        }
        System.out.println("先把数组留好位置再装满: size=" + planned.size());

        section("trim-to-size");
        ArrayList<Integer> trimmed = new ArrayList<Integer>(1000);
        trimmed.add(1);
        trimmed.add(2);
        trimmed.trimToSize();
        System.out.println("扔掉多余容量后: " + trimmed + "，size 不变 " + trimmed.size());
    }
}
