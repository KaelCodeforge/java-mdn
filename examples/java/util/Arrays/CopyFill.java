import java.util.Arrays;

/** copyOf / copyOfRange / fill 的示例：输出由 doctest 脚本注入 */
public class CopyFill {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("copy-of-grow");
        int[] small = {1, 2, 3};
        int[] big = Arrays.copyOf(small, 5);
        System.out.println("扩到 5 个: " + Arrays.toString(big));

        section("copy-of-shrink");
        int[] cut = Arrays.copyOf(small, 2);
        System.out.println("缩到 2 个: " + Arrays.toString(cut));
        System.out.println("原数组没变: " + Arrays.toString(small));

        section("copy-of-type");
        String[] strs = {"a"};
        Object[] objs = Arrays.copyOf(strs, 2, Object[].class);
        System.out.println("换个数组类型: " + Arrays.toString(objs));
        System.out.println("得到的是 Object[]: " + (objs instanceof Object[]));

        section("copy-of-range");
        int[] nums = {10, 20, 30, 40, 50};
        System.out.println("取 [1, 4): " + Arrays.toString(Arrays.copyOfRange(nums, 1, 4)));
        System.out.println("toIndex 超长会补 0: " + Arrays.toString(Arrays.copyOfRange(nums, 3, 7)));
        System.out.println("fromIndex == length 给两个 0: " + Arrays.toString(Arrays.copyOfRange(nums, 5, 7)));
        try {
            Arrays.copyOfRange(nums, 7, 9);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("fromIndex > length -> " + e.getClass().getSimpleName());
        }

        section("fill-basic");
        int[] grid = new int[5];
        Arrays.fill(grid, 7);
        System.out.println("全填 7: " + Arrays.toString(grid));
        String[] names = new String[3];
        Arrays.fill(names, "x");
        System.out.println("对象数组同样: " + Arrays.toString(names));

        section("fill-range");
        int[] part = new int[6];
        Arrays.fill(part, 1, 4, 9);
        System.out.println("只填 [1, 4): " + Arrays.toString(part));

        section("fill-invalid");
        try {
            Arrays.fill(part, 4, 2, 9);
        } catch (IllegalArgumentException e) {
            System.out.println("fromIndex > toIndex -> " + e.getClass().getSimpleName());
        }
        try {
            Arrays.fill(part, -1, 3, 9);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("越界 -> " + e.getClass().getSimpleName());
        }
    }
}
