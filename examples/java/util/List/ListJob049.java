import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListJob049 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("toArray-basic");
        List<String> list = new ArrayList<>(Arrays.asList("a", "b", "c"));
        Object[] objects = list.toArray();
        System.out.println("数组长度 = " + objects.length);
        System.out.println("数组内容 = " + Arrays.toString(objects));
        System.out.println("数组类型 = " + objects.getClass().getSimpleName());
        objects[0] = "changed";
        System.out.println("修改返回的数组不影响列表 = " + list);

        section("toArray-typed");
        List<String> words = new ArrayList<>(Arrays.asList("x", "y"));
        String[] exact = words.toArray(new String[2]);
        System.out.println("容量刚好: " + Arrays.toString(exact));
        String[] roomy = new String[4];
        String[] returned = words.toArray(roomy);
        System.out.println("容量有多余时返回原数组本身: " + (returned == roomy));
        System.out.println("多余位置置为 null: " + Arrays.toString(returned));
        System.out.println("roomy[2] == null: " + (roomy[2] == null));
        String[] empty = words.toArray(new String[0]);
        System.out.println("传入空数组得到新数组: " + Arrays.toString(empty));
        System.out.println("新数组类型 = " + empty.getClass().getName());
        try {
            words.toArray(new Integer[0]);
        } catch (ArrayStoreException e) {
            System.out.println("元素类型不匹配 -> " + e.getClass().getSimpleName());
        }
        try {
            words.toArray(null);
        } catch (NullPointerException e) {
            System.out.println("传入 null -> " + e.getClass().getSimpleName());
        }
    }
}
