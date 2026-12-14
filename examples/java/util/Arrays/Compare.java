import java.util.Arrays;

/** equals / deepEquals / hashCode / deepHashCode / toString / deepToString 的示例 */
public class Compare {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("equals-vs-array");
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("a.equals(b) -> " + a.equals(b) + "（Object.equals 比引用）");
        System.out.println("a == b -> " + (a == b));
        System.out.println("Arrays.equals(a, b) -> " + Arrays.equals(a, b));

        section("equals-length");
        System.out.println("长度不同 -> " + Arrays.equals(new int[] {1}, new int[] {1, 2}));
        System.out.println("顺序不同 -> " + Arrays.equals(new int[] {1, 2}, new int[] {2, 1}));

        section("deep-equals");
        Object[] x = {new int[] {1, 2}, new int[] {3}};
        Object[] y = {new int[] {1, 2}, new int[] {3}};
        System.out.println("Arrays.equals(x, y) -> " + Arrays.equals(x, y) + "（内层数组还是比引用）");
        System.out.println("Arrays.deepEquals(x, y) -> " + Arrays.deepEquals(x, y));

        section("null-safe");
        int[] none = null;
        System.out.println("两个 null -> " + Arrays.equals(none, null));
        System.out.println("一个 null -> " + Arrays.equals(none, a));

        section("hash-code");
        int[] h1 = {1, 2, 3};
        int[] h2 = {1, 2, 3};
        int[] h3 = {1, 2, 4};
        System.out.println("内容相同哈希相同: " + (Arrays.hashCode(h1) == Arrays.hashCode(h2)));
        System.out.println("内容不同哈希不同: " + (Arrays.hashCode(h1) != Arrays.hashCode(h3)));
        System.out.println("Arrays.hashCode(h1) -> " + Arrays.hashCode(h1));
        System.out.println("h1.hashCode() 是 identity，与内容无关: " + (h1.hashCode() != Arrays.hashCode(h1)));

        section("deep-hash-code");
        Object[] d1 = {new int[] {1, 2}, new int[] {3}};
        Object[] d2 = {new int[] {1, 2}, new int[] {3}};
        System.out.println("内层数组也算内容: " + (Arrays.deepHashCode(d1) == Arrays.deepHashCode(d2)));
        System.out.println("Arrays.hashCode(d1) 与 deepHashCode 不同: "
                + (Arrays.hashCode(d1) != Arrays.deepHashCode(d1)));

        section("to-string");
        int[] nums = {1, 2, 3};
        System.out.println("nums.toString() 是 [I@ 开头: " + nums.toString().startsWith("[I@"));
        System.out.println("Arrays.toString(nums) -> " + Arrays.toString(nums));
        System.out.println("空数组 -> " + Arrays.toString(new int[0]));
        System.out.println("null -> " + Arrays.toString((int[]) null));

        section("to-string-2d");
        int[][] grid = {{1, 2}, {3, 4}};
        System.out.println("Arrays.toString(grid) 内层还是地址: " + Arrays.toString(grid).contains("[I@"));
        System.out.println("Arrays.deepToString(grid) -> " + Arrays.deepToString(grid));

        section("deep-to-string-cycle");
        Object[] self = new Object[1];
        self[0] = self;
        System.out.println("自引用 -> " + Arrays.deepToString(self));
    }
}
