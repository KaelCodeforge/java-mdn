import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;

/** EnumSet 的静态工厂、复制、补集、区间与克隆 */
public class EnumSetJob080 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    public static void main(String[] args) {
        section("class-overview");
        EnumSet<Day> weekend = EnumSet.of(Day.SAT, Day.SUN);
        System.out.println("weekend = " + weekend);
        System.out.println("contains(MON) = " + weekend.contains(Day.MON));
        System.out.println("迭代顺序按枚举声明 = " + EnumSet.of(Day.SUN, Day.MON, Day.FRI));
        try {
            weekend.add(null);
        } catch (NullPointerException e) {
            System.out.println("插入 null 抛 " + e.getClass().getSimpleName());
        }
        System.out.println("测试 null 存在性返回 = " + weekend.contains(null));

        section("allOf-basic");
        EnumSet<Day> all = EnumSet.allOf(Day.class);
        System.out.println("allOf size = " + all.size() + ", 内容 = " + all);
        System.out.println("包含 SUN = " + all.contains(Day.SUN));
        try {
            EnumSet.allOf(null);
        } catch (NullPointerException e) {
            System.out.println("allOf(null) -> NullPointerException");
        }
        try {
            EnumSet.allOf((Class) String.class);
        } catch (ClassCastException e) {
            System.out.println("非枚举类型 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("clone-basic");
        EnumSet<Day> original = EnumSet.of(Day.MON, Day.FRI);
        EnumSet<Day> copy = original.clone();
        System.out.println("copy 内容 = " + copy);
        System.out.println("copy != original: " + (copy != original));
        System.out.println("copy.equals(original): " + copy.equals(original));
        copy.add(Day.SUN);
        System.out.println("修改 copy 后 = " + copy);
        System.out.println("original 不受影响 = " + original);

        section("complementOf-basic");
        EnumSet<Day> weekend2 = EnumSet.of(Day.SAT, Day.SUN);
        EnumSet<Day> workdays = EnumSet.complementOf(weekend2);
        System.out.println("weekend 的补集 = " + workdays);
        System.out.println("原集合未被修改 = " + weekend2);
        System.out.println("allOf 的补集 = " + EnumSet.complementOf(EnumSet.allOf(Day.class)));
        System.out.println("noneOf 的补集 = " + EnumSet.complementOf(EnumSet.noneOf(Day.class)));
        try {
            EnumSet.complementOf(null);
        } catch (NullPointerException e) {
            System.out.println("complementOf(null) -> NullPointerException");
        }

        section("copyOf-collection");
        EnumSet<Day> fromList = EnumSet.copyOf(Arrays.asList(Day.WED, Day.MON, Day.WED));
        System.out.println("从 List 复制 = " + fromList);
        try {
            EnumSet.copyOf(new ArrayList<Day>());
        } catch (IllegalArgumentException e) {
            System.out.println("空 Collection -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            EnumSet.copyOf((Collection<Day>) null);
        } catch (NullPointerException e) {
            System.out.println("Collection 为 null -> NullPointerException");
        }

        section("copyOf-enumset");
        EnumSet<Day> base = EnumSet.of(Day.TUE, Day.THU);
        EnumSet<Day> copied = EnumSet.copyOf(base);
        System.out.println("copyOf(EnumSet) = " + copied);
        System.out.println("是独立副本 = " + (copied != base));
        copied.add(Day.SUN);
        System.out.println("修改副本后 base = " + base);
        try {
            EnumSet.copyOf((EnumSet<Day>) null);
        } catch (NullPointerException e) {
            System.out.println("EnumSet 为 null -> NullPointerException");
        }

        section("noneOf-basic");
        EnumSet<Day> empty = EnumSet.noneOf(Day.class);
        System.out.println("初始 size = " + empty.size() + ", isEmpty = " + empty.isEmpty());
        empty.add(Day.FRI);
        System.out.println("add(FRI) 后 = " + empty);
        try {
            EnumSet.noneOf(null);
        } catch (NullPointerException e) {
            System.out.println("noneOf(null) -> NullPointerException");
        }

        section("of-fixed-arity");
        System.out.println("1 个 = " + EnumSet.of(Day.MON));
        System.out.println("2 个 = " + EnumSet.of(Day.MON, Day.FRI));
        System.out.println("3 个 = " + EnumSet.of(Day.MON, Day.WED, Day.FRI));
        System.out.println("4 个 = " + EnumSet.of(Day.MON, Day.TUE, Day.WED, Day.THU));
        System.out.println("5 个 = " + EnumSet.of(Day.MON, Day.TUE, Day.WED, Day.THU, Day.FRI));

        section("of-varargs");
        EnumSet<Day> allDays = EnumSet.of(Day.MON, Day.TUE, Day.WED, Day.THU, Day.FRI, Day.SAT, Day.SUN);
        System.out.println("7 个走 varargs = " + allDays);
        System.out.println("重复元素去重 = " + EnumSet.of(Day.SUN, Day.SUN));
        try {
            EnumSet.of(Day.MON, (Day) null);
        } catch (NullPointerException e) {
            System.out.println("元素为 null -> NullPointerException");
        }
        try {
            EnumSet.of(Day.MON, (Day[]) null);
        } catch (NullPointerException e) {
            System.out.println("rest 为 null -> NullPointerException");
        }

        section("range-basic");
        System.out.println("MON..FRI = " + EnumSet.range(Day.MON, Day.FRI));
        System.out.println("WED..WED = " + EnumSet.range(Day.WED, Day.WED));
        System.out.println("MON..SUN = " + EnumSet.range(Day.MON, Day.SUN));
        try {
            EnumSet.range(Day.FRI, Day.MON);
        } catch (IllegalArgumentException e) {
            System.out.println("from > to -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            EnumSet.range(null, Day.MON);
        } catch (NullPointerException e) {
            System.out.println("from 为 null -> NullPointerException");
        }
        try {
            EnumSet.range(Day.MON, null);
        } catch (NullPointerException e) {
            System.out.println("to 为 null -> NullPointerException");
        }
    }
}
