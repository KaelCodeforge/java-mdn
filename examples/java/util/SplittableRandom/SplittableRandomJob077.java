import java.util.Arrays;
import java.util.SplittableRandom;
import java.util.stream.Collectors;

/** SplittableRandom 的构造、各类随机值、流式方法与 split */
public class SplittableRandomJob077 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        SplittableRandom overview = new SplittableRandom(42L);
        System.out.println("nextInt() -> " + overview.nextInt());
        System.out.println("nextLong() -> " + overview.nextLong());
        SplittableRandom first = new SplittableRandom(42L);
        SplittableRandom second = new SplittableRandom(42L);
        System.out.println("相同种子首值一致 -> " + (first.nextInt() == second.nextInt()));

        section("constructors-seed");
        SplittableRandom a = new SplittableRandom(42L);
        SplittableRandom b = new SplittableRandom(42L);
        System.out.println("a.nextInt() -> " + a.nextInt());
        System.out.println("b.nextInt() -> " + b.nextInt());
        System.out.println("同种子序列相同 -> " + (a.nextInt() == b.nextInt()));
        SplittableRandom c = new SplittableRandom(43L);
        System.out.println("换一个种子首值不同 -> " + (new SplittableRandom(42L).nextInt() != c.nextInt()));

        section("constructors-noarg");
        SplittableRandom rngNoArg = new SplittableRandom();
        boolean inRangeNoArg = true;
        for (int i = 0; i < 20; i++) {
            int v = rngNoArg.nextInt(100);
            if (v < 0 || v >= 100) inRangeNoArg = false;
        }
        System.out.println("无参构造的 nextInt(100) 全落在 [0, 100) -> " + inRangeNoArg);
        SplittableRandom otherNoArg = new SplittableRandom();
        int otherValue = otherNoArg.nextInt(100);
        System.out.println("另一个无参实例也落在 [0, 100) -> " + (otherValue >= 0 && otherValue < 100));

        section("doubles-basic");
        SplittableRandom rngDoubles = new SplittableRandom(42L);
        System.out.println("doubles(4) -> " + rngDoubles.doubles(4)
                .mapToObj(d -> String.format("%.6f", d))
                .collect(Collectors.joining(", ")));
        System.out.println("doubles(3).count() -> " + new SplittableRandom(42L).doubles(3).count());

        section("doubles-bounded");
        SplittableRandom rngBounded = new SplittableRandom(42L);
        double[] doubleArr = rngBounded.doubles(4, 1.0, 2.0).toArray();
        boolean doubleInRange = true;
        for (double d : doubleArr) {
            if (d < 1.0 || d >= 2.0) doubleInRange = false;
        }
        System.out.println("doubles(4, 1.0, 2.0) 全落在 [1.0, 2.0) -> " + doubleInRange);
        System.out.println("首个值（保留 6 位小数）-> " + String.format("%.6f", doubleArr[0]));

        section("doubles-invalid");
        try {
            new SplittableRandom(42L).doubles(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("doubles(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).doubles(2.0, 1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("doubles(2.0, 1.0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("ints-basic");
        SplittableRandom rngInts = new SplittableRandom(42L);
        System.out.println("ints(5) -> " + Arrays.toString(rngInts.ints(5).toArray()));

        section("ints-bounded");
        SplittableRandom rngIntsBounded = new SplittableRandom(42L);
        int[] intArr = rngIntsBounded.ints(5, 10, 20).toArray();
        boolean intInRange = true;
        for (int v : intArr) {
            if (v < 10 || v >= 20) intInRange = false;
        }
        System.out.println("ints(5, 10, 20) -> " + Arrays.toString(intArr));
        System.out.println("全落在 [10, 20) -> " + intInRange);

        section("ints-invalid");
        try {
            new SplittableRandom(42L).ints(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("ints(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).ints(5, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("ints(5, 5) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).ints(3, 20, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("ints(3, 20, 10) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("longs-basic");
        SplittableRandom rngLongs = new SplittableRandom(42L);
        System.out.println("longs(4) -> " + Arrays.toString(rngLongs.longs(4).toArray()));

        section("longs-bounded");
        SplittableRandom rngLongsBounded = new SplittableRandom(42L);
        long[] longArr = rngLongsBounded.longs(4, 100L, 200L).toArray();
        boolean longInRange = true;
        for (long v : longArr) {
            if (v < 100L || v >= 200L) longInRange = false;
        }
        System.out.println("longs(4, 100, 200) -> " + Arrays.toString(longArr));
        System.out.println("全落在 [100, 200) -> " + longInRange);

        section("longs-invalid");
        try {
            new SplittableRandom(42L).longs(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("longs(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).longs(1L, 1L);
        } catch (IllegalArgumentException e) {
            System.out.println("longs(1, 1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("nextBoolean-basic");
        SplittableRandom rngBool = new SplittableRandom(42L);
        StringBuilder boolSeq = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            if (i > 0) boolSeq.append(", ");
            boolSeq.append(rngBool.nextBoolean());
        }
        System.out.println("nextBoolean() 八次 -> " + boolSeq);

        section("nextDouble-basic");
        SplittableRandom rngNextDouble = new SplittableRandom(42L);
        System.out.println("nextDouble() -> " + String.format("%.6f", rngNextDouble.nextDouble()));
        System.out.println("nextDouble(10.0) -> " + String.format("%.6f", rngNextDouble.nextDouble(10.0)));
        System.out.println("nextDouble(5.0, 6.0) -> " + String.format("%.6f", rngNextDouble.nextDouble(5.0, 6.0)));

        section("nextDouble-range");
        SplittableRandom rngDoubleRange = new SplittableRandom(42L);
        boolean inUnit = true;
        for (int i = 0; i < 50; i++) {
            double unit = rngDoubleRange.nextDouble();
            if (unit < 0.0 || unit >= 1.0) inUnit = false;
        }
        System.out.println("nextDouble() 全落在 [0.0, 1.0) -> " + inUnit);
        boolean inBounds = true;
        for (int i = 0; i < 50; i++) {
            double bounded = rngDoubleRange.nextDouble(-2.0, 3.0);
            if (bounded < -2.0 || bounded >= 3.0) inBounds = false;
        }
        System.out.println("nextDouble(-2.0, 3.0) 全落在 [-2.0, 3.0) -> " + inBounds);

        section("nextDouble-invalid");
        try {
            new SplittableRandom(42L).nextDouble(0.0);
        } catch (IllegalArgumentException e) {
            System.out.println("nextDouble(0.0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).nextDouble(2.0, 2.0);
        } catch (IllegalArgumentException e) {
            System.out.println("nextDouble(2.0, 2.0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("nextInt-basic");
        SplittableRandom rngNextInt = new SplittableRandom(42L);
        System.out.println("nextInt() -> " + rngNextInt.nextInt());
        System.out.println("nextInt(100) -> " + rngNextInt.nextInt(100));
        System.out.println("nextInt(10, 20) -> " + rngNextInt.nextInt(10, 20));

        section("nextInt-invalid");
        try {
            new SplittableRandom(42L).nextInt(0);
        } catch (IllegalArgumentException e) {
            System.out.println("nextInt(0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).nextInt(5, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("nextInt(5, 5) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("nextLong-basic");
        SplittableRandom rngNextLong = new SplittableRandom(42L);
        System.out.println("nextLong() -> " + rngNextLong.nextLong());
        System.out.println("nextLong(100) -> " + rngNextLong.nextLong(100));
        System.out.println("nextLong(10, 20) -> " + rngNextLong.nextLong(10, 20));

        section("nextLong-invalid");
        try {
            new SplittableRandom(42L).nextLong(-1L);
        } catch (IllegalArgumentException e) {
            System.out.println("nextLong(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new SplittableRandom(42L).nextLong(5, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("nextLong(5, 5) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("split-basic");
        SplittableRandom original = new SplittableRandom(42L);
        SplittableRandom child = original.split();
        System.out.println("split() 返回与原对象不同的新实例 -> " + (child != original));
        System.out.println("original.nextInt(1000) -> " + original.nextInt(1000));
        int childFirst = child.nextInt(1000);
        System.out.println("child.nextInt(1000) -> " + childFirst);
        SplittableRandom reference = new SplittableRandom(42L);
        System.out.println("同种子的 split 序列可复现 -> " + (reference.split().nextInt(1000) == childFirst));
    }
}
