import java.util.Arrays;
import java.util.Comparator;

/** sort / parallelSort / binarySearch 的示例：输出由 doctest 脚本注入 */
public class Sort {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("sort-basic");
        int[] nums = {5, 2, 8, 1};
        Arrays.sort(nums);
        System.out.println("int[] 排序后: " + Arrays.toString(nums));
        String[] words = {"pear", "apple", "fig"};
        Arrays.sort(words);
        System.out.println("String[] 排序后: " + Arrays.toString(words));

        section("sort-range");
        int[] part = {9, 5, 3, 7, 1};
        Arrays.sort(part, 1, 4);
        System.out.println("只排 [1, 4): " + Arrays.toString(part));

        section("sort-comparator");
        String[] byLen = {"ccc", "a", "bb"};
        Arrays.sort(byLen, Comparator.comparingInt(String::length));
        System.out.println("按长度: " + Arrays.toString(byLen));

        section("sort-stable");
        String[] words2 = {"bb", "a", "cc", "d"};
        Arrays.sort(words2, Comparator.comparingInt(String::length));
        System.out.println("等长保持原顺序（稳定）: " + Arrays.toString(words2));

        section("parallel-sort");
        int[] big = new int[1000];
        for (int i = 0; i < big.length; i++) {
            big[i] = (i * 37) % 1000;
        }
        Arrays.parallelSort(big);
        System.out.println("首尾: " + big[0] + " … " + big[big.length - 1]);

        section("binary-search");
        int[] sorted = {1, 3, 5, 7, 9};
        System.out.println("找 5 -> " + Arrays.binarySearch(sorted, 5));
        System.out.println("找 4 -> " + Arrays.binarySearch(sorted, 4) + "（负数 = -(插入点) - 1）");
        System.out.println("找 0 -> " + Arrays.binarySearch(sorted, 0));
        System.out.println("找 99 -> " + Arrays.binarySearch(sorted, 99));

        section("binary-search-range");
        int[] range = {1, 3, 5, 7, 9};
        System.out.println("只在 [1, 3) 里找 5 -> " + Arrays.binarySearch(range, 1, 3, 5));
        System.out.println("只在 [1, 3) 里找 7 -> " + Arrays.binarySearch(range, 1, 3, 7));

        section("unsorted-result");
        int[] notSorted = {3, 1, 4, 1, 5};
        System.out.println("对无序数组查找 4 -> " + Arrays.binarySearch(notSorted, 4) + "（结果不可信）");
    }
}
