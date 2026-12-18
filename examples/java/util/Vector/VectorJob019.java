import java.util.Vector;

/** Vector 的 toArray / toString / trimToSize 示例（Job 019）。 */
public class VectorJob019 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("toArray-basic");
        Vector<String> v = new Vector<String>();
        v.add("A");
        v.add("B");
        v.add("C");
        Object[] objects = v.toArray();
        System.out.println("toArray() 的运行时类型: " + objects.getClass().getName());
        System.out.println("toArray() 长度: " + objects.length);
        System.out.println("toArray()[1]: " + objects[1]);
        objects[0] = "X";
        System.out.println("改返回的数组不影响 Vector: " + v.get(0));

        String[] exact = new String[3];
        String[] same = v.toArray(exact);
        System.out.println("数组刚好够大时返回同一数组: " + (same == exact));
        System.out.println("exact[2]: " + exact[2]);

        String[] bigger = new String[5];
        String[] result = v.toArray(bigger);
        System.out.println("数组更大时返回同一数组: " + (result == bigger));
        System.out.println("bigger[3]（紧跟末尾置 null）: " + bigger[3]);

        String[] smaller = new String[1];
        String[] grown = v.toArray(smaller);
        System.out.println("数组太小则新分配: " + (grown != smaller));
        System.out.println("新数组长度: " + grown.length + "，元素: " + grown[0] + "," + grown[1] + "," + grown[2]);

        section("toArray-errors");
        Vector<Object> mixed = new Vector<Object>();
        mixed.add("str");
        mixed.add(Integer.valueOf(1));
        try {
            mixed.toArray(new String[2]);
        } catch (ArrayStoreException ex) {
            System.out.println("元素类型不匹配 -> " + ex.getClass().getName());
        }
        try {
            v.toArray(null);
        } catch (NullPointerException ex) {
            System.out.println("传入 null -> " + ex.getClass().getName());
        }

        section("toString-basic");
        Vector<String> names = new Vector<String>();
        System.out.println("空 Vector: [" + names + "]");
        names.add("甲");
        names.add("乙");
        names.add("丙");
        String text = names.toString();
        System.out.println("toString() -> " + text);
        System.out.println("与方括号拼接一致: " + text.equals("[甲, 乙, 丙]"));

        section("trimToSize-basic");
        Vector<Integer> nums = new Vector<Integer>(10);
        nums.add(1);
        nums.add(2);
        System.out.println("添加 2 个元素后 size=" + nums.size() + "，capacity=" + nums.capacity());
        nums.trimToSize();
        System.out.println("trimToSize 后 size=" + nums.size() + "，capacity=" + nums.capacity());
        nums.trimToSize();
        System.out.println("再次 trimToSize 不变: capacity=" + nums.capacity());
        nums.add(3);
        System.out.println("继续添加仍可用: " + nums);
    }
}
