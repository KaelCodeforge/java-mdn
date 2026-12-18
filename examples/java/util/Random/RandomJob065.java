import java.util.Arrays;
import java.util.Random;

/** Random 的常用用法：构造、设种子、各类 next 方法、高斯分布与流式方法 */
public class RandomJob065 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 暴露受保护的 next(int bits) 以便演示 */
    static class ExposedRandom extends Random {
        ExposedRandom(long seed) {
            super(seed);
        }

        int nextBits(int bits) {
            return next(bits);
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        Random first = new Random(42L);
        Random second = new Random(42L);
        System.out.println("first.nextInt() -> " + first.nextInt());
        System.out.println("second.nextInt() -> " + second.nextInt());
        System.out.println("下一次仍然一致 -> " + (first.nextInt() == second.nextInt()));
        Random different = new Random(43L);
        System.out.println("换一个 seed 的第一个值 -> " + different.nextInt());

        section("constructors-seed");
        Random direct = new Random(7L);
        Random viaSetSeed = new Random();
        viaSetSeed.setSeed(7L);
        System.out.println("new Random(7) 的 nextInt -> " + direct.nextInt());
        System.out.println("new Random()+setSeed(7) 的 nextInt -> " + viaSetSeed.nextInt());
        System.out.println("两者一致 -> " + (direct.nextInt() == viaSetSeed.nextInt()));

        section("constructors-no-arg");
        Random noArg = new Random();
        int bounded = noArg.nextInt(10);
        System.out.println("无参构造后 nextInt(10) 落在 [0, 10) -> " + (bounded >= 0 && bounded < 10));
        System.out.println("无参构造的 nextInt(1) 恒为 0 -> " + new Random().nextInt(1));

        section("setSeed-reset");
        Random reseeded = new Random(99L);
        int beforeReset = reseeded.nextInt();
        reseeded.setSeed(99L);
        System.out.println("setSeed 后回到初始状态 -> " + (reseeded.nextInt() == beforeReset));
        Random reference = new Random(99L);
        reference.nextInt();
        System.out.println("重置后 nextLong 也可复现 -> " + (reseeded.nextLong() == reference.nextLong()));

        section("setSeed-gaussian-cache");
        Random cached = new Random(5L);
        cached.nextGaussian();
        cached.setSeed(5L);
        Random fresh = new Random(5L);
        System.out.println("setSeed 清掉缓存的第二个高斯值 -> " + (cached.nextGaussian() == fresh.nextGaussian()));

        section("setSeed-48-bits");
        Random low = new Random(1L);
        Random high = new Random(1L | (1L << 48));
        System.out.println("只差第 49 位的两个 seed 产生相同序列 -> " + (low.nextInt() == high.nextInt() && low.nextLong() == high.nextLong()));

        section("nextInt-basic");
        Random intsRng = new Random(42L);
        System.out.println("nextInt() -> " + intsRng.nextInt());
        System.out.println("nextInt() -> " + intsRng.nextInt());
        System.out.println("nextInt(1) 永远为 0 -> " + intsRng.nextInt(1));

        section("nextInt-bound");
        Random boundRng = new Random(42L);
        StringBuilder bounds = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) bounds.append(", ");
            bounds.append(boundRng.nextInt(10));
        }
        System.out.println("nextInt(10) 五次 -> " + bounds);
        boolean allInRange = true;
        for (int i = 0; i < 20; i++) {
            int v = boundRng.nextInt(16);
            if (v < 0 || v >= 16) allInRange = false;
        }
        System.out.println("nextInt(16) 全落在 [0, 16) -> " + allInRange);

        section("nextInt-invalid");
        try {
            new Random(42L).nextInt(0);
        } catch (IllegalArgumentException e) {
            System.out.println("bound=0 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).nextInt(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("bound=-5 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("nextLong-basic");
        Random longRng = new Random(42L);
        System.out.println("nextLong() -> " + longRng.nextLong());
        System.out.println("nextLong() -> " + longRng.nextLong());

        section("nextBoolean-basic");
        Random boolRng = new Random(42L);
        int trueCount = 0;
        StringBuilder seq = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            boolean v = boolRng.nextBoolean();
            if (v) trueCount++;
            if (i > 0) seq.append(", ");
            seq.append(v);
        }
        System.out.println("十次 nextBoolean -> " + seq);
        System.out.println("其中 true 个数 -> " + trueCount);

        section("nextFloat-basic");
        Random floatRng = new Random(42L);
        float f = floatRng.nextFloat();
        System.out.println("nextFloat() -> " + f);
        System.out.println("落在 [0.0f, 1.0f) -> " + (f >= 0.0f && f < 1.0f));

        section("nextDouble-basic");
        Random doubleRng = new Random(42L);
        double d = doubleRng.nextDouble();
        System.out.println("nextDouble() -> " + d);
        System.out.println("落在 [0.0, 1.0) -> " + (d >= 0.0 && d < 1.0));

        section("nextGaussian-basic");
        Random gaussRng = new Random(42L);
        double g1 = gaussRng.nextGaussian();
        double g2 = gaussRng.nextGaussian();
        System.out.println("前两个 nextGaussian -> " + Math.round(g1 * 10000) / 10000.0 + ", " + Math.round(g2 * 10000) / 10000.0);
        Random statsRng = new Random(42L);
        double sum = 0.0;
        double sumSq = 0.0;
        int n = 10000;
        for (int i = 0; i < n; i++) {
            double v = statsRng.nextGaussian();
            sum += v;
            sumSq += v * v;
        }
        double mean = sum / n;
        double std = Math.sqrt(sumSq / n - mean * mean);
        System.out.println("一万个样本均值(保留三位) -> " + Math.round(mean * 1000) / 1000.0);
        System.out.println("一万个样本标准差(保留三位) -> " + Math.round(std * 1000) / 1000.0);

        section("nextBytes-basic");
        Random byteRng = new Random(42L);
        byte[] bytes = new byte[8];
        byteRng.nextBytes(bytes);
        System.out.println("填好的字节 -> " + Arrays.toString(bytes));
        byte[] empty = new byte[0];
        byteRng.nextBytes(empty);
        System.out.println("空数组长度不变 -> " + empty.length);
        try {
            byteRng.nextBytes(null);
        } catch (NullPointerException e) {
            System.out.println("nextBytes(null) 抛: " + e.getClass().getSimpleName());
        }

        section("next-basic");
        ExposedRandom exposed = new ExposedRandom(123456789L);
        System.out.println("next(1) -> " + exposed.nextBits(1));
        System.out.println("next(4) -> " + exposed.nextBits(4));
        System.out.println("next(31) -> " + exposed.nextBits(31));
        ExposedRandom compareExposed = new ExposedRandom(123456789L);
        Random compareRef = new Random(123456789L);
        System.out.println("next(32) 与 nextInt() 一致 -> " + (compareExposed.nextBits(32) == compareRef.nextInt()));

        section("ints-streamSize");
        int[] intsFixed = new Random(42L).ints(5).toArray();
        System.out.println("ints(5) -> " + Arrays.toString(intsFixed));

        section("ints-range");
        int[] intsBounded = new Random(42L).ints(5, 10, 20).toArray();
        boolean intsInRange = true;
        for (int v : intsBounded) {
            if (v < 10 || v >= 20) intsInRange = false;
        }
        System.out.println("ints(5, 10, 20) -> " + Arrays.toString(intsBounded));
        System.out.println("全部落在 [10, 20) -> " + intsInRange);
        int[] intsUnboundedRange = new Random(42L).ints(10, 20).limit(4).toArray();
        System.out.println("ints(10, 20).limit(4) -> " + Arrays.toString(intsUnboundedRange));

        section("ints-unbounded");
        int[] intsPrefix = new Random(42L).ints().limit(4).toArray();
        System.out.println("ints().limit(4) -> " + Arrays.toString(intsPrefix));

        section("ints-invalid");
        try {
            new Random(42L).ints(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("streamSize=-1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).ints(10, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("origin>=bound 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).ints(1, 10, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("带 size 的非法范围抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("longs-streamSize");
        long[] longsFixed = new Random(42L).longs(3).toArray();
        System.out.println("longs(3) -> " + Arrays.toString(longsFixed));

        section("longs-range");
        long[] longsBounded = new Random(42L).longs(4, 10L, 20L).toArray();
        boolean longsInRange = true;
        for (long v : longsBounded) {
            if (v < 10L || v >= 20L) longsInRange = false;
        }
        System.out.println("longs(4, 10, 20) -> " + Arrays.toString(longsBounded));
        System.out.println("全部落在 [10, 20) -> " + longsInRange);
        long[] longsUnboundedRange = new Random(42L).longs(100L, 200L).limit(3).toArray();
        System.out.println("longs(100, 200).limit(3) -> " + Arrays.toString(longsUnboundedRange));

        section("longs-unbounded");
        long[] longsPrefix = new Random(42L).longs().limit(3).toArray();
        System.out.println("longs().limit(3) -> " + Arrays.toString(longsPrefix));

        section("longs-invalid");
        try {
            new Random(42L).longs(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("streamSize=-1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).longs(5L, 5L);
        } catch (IllegalArgumentException e) {
            System.out.println("origin>=bound 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).longs(1, 100L, 50L);
        } catch (IllegalArgumentException e) {
            System.out.println("带 size 的非法范围抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("doubles-streamSize");
        double[] doublesFixed = new Random(42L).doubles(3).toArray();
        System.out.println("doubles(3) -> " + Arrays.toString(doublesFixed));

        section("doubles-range");
        double[] doublesBounded = new Random(42L).doubles(4, 1.0, 2.0).toArray();
        boolean doublesInRange = true;
        for (double v : doublesBounded) {
            if (!(v >= 1.0 && v < 2.0)) doublesInRange = false;
        }
        System.out.println("doubles(4, 1.0, 2.0) -> " + Arrays.toString(doublesBounded));
        System.out.println("全部落在 [1.0, 2.0) -> " + doublesInRange);
        double[] doublesUnboundedRange = new Random(42L).doubles(-1.0, 1.0).limit(3).toArray();
        System.out.println("doubles(-1.0, 1.0).limit(3) -> " + Arrays.toString(doublesUnboundedRange));

        section("doubles-unbounded");
        double[] doublesPrefix = new Random(42L).doubles().limit(3).toArray();
        System.out.println("doubles().limit(3) -> " + Arrays.toString(doublesPrefix));

        section("doubles-invalid");
        try {
            new Random(42L).doubles(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("streamSize=-1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).doubles(2.0, 2.0);
        } catch (IllegalArgumentException e) {
            System.out.println("origin>=bound 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).doubles(1, 3.0, 2.0);
        } catch (IllegalArgumentException e) {
            System.out.println("带 size 的非法范围抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new Random(42L).doubles(Double.NaN, 1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("origin 为 NaN 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
    }
}
