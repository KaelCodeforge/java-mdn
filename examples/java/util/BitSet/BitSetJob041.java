import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.BitSet;

public class BitSetJob041 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static BitSet of(int... bits) {
        BitSet bs = new BitSet();
        for (int b : bits) {
            bs.set(b);
        }
        return bs;
    }

    public static void main(String[] args) {
        section("toLongArray-basic");
        {
        BitSet s = of(0, 1, 63, 64);
        long[] longs = s.toLongArray();
        System.out.println("{0,1,63,64} toLongArray() 长度 -> " + longs.length + "（(length()+63)/64 = " + ((s.length() + 63) / 64) + "）");
        System.out.println("longs[0] 十六进制 -> " + String.format("0x%016x", longs[0]) + "（bit0、bit1、bit63）");
        System.out.println("longs[1] 十六进制 -> " + String.format("0x%016x", longs[1]) + "（bit64 落在第 1 个 long 的 bit0）");
        System.out.println("按公式还原 s.get(64) -> " + ((longs[64 / 64] & (1L << (64 % 64))) != 0));
        System.out.println("空 BitSet toLongArray() 长度 -> " + new BitSet().toLongArray().length);
        longs[0] = 0L;
        System.out.println("改返回数组后原 BitSet 不变 -> " + s);
        }
        section("toLongArray-roundtrip");
        {
        BitSet src = of(0, 5, 64, 130);
        BitSet restored = BitSet.valueOf(src.toLongArray());
        System.out.println("toLongArray 再 valueOf 还原 -> " + restored + "，equals=" + src.equals(restored));
        }
        section("toString-basic");
        {
        BitSet drPepper = new BitSet();
        System.out.println("空 BitSet toString() -> " + drPepper.toString());
        drPepper.set(2);
        System.out.println("set(2) 后 -> " + drPepper.toString());
        drPepper.set(4);
        drPepper.set(10);
        System.out.println("再 set(4)、set(10) -> " + drPepper.toString());
        BitSet high = of(0, 1, 63, 64);
        System.out.println("{0,1,63,64} -> " + high);
        }
        section("valueOf-byte");
        {
        byte[] bytes = new byte[] {0x15, 0x02};
        BitSet fromBytes = BitSet.valueOf(bytes);
        System.out.println("valueOf(byte[]{0x15, 0x02}) -> " + fromBytes + "（小端：第 0 字节 bit0/2/4，第 1 字节 bit1 即下标 9）");
        System.out.println("get(0)=" + fromBytes.get(0) + "，get(2)=" + fromBytes.get(2) + "，get(9)=" + fromBytes.get(9));
        System.out.println("空数组 valueOf -> " + BitSet.valueOf(new byte[0]) + "，isEmpty=" + BitSet.valueOf(new byte[0]).isEmpty());
        System.out.println("末尾多余的 0 字节被忽略 -> " + BitSet.valueOf(new byte[] {0x01, 0x00}));
        System.out.println("和 toByteArray 往返 -> " + Arrays.equals(bytes, fromBytes.toByteArray()));
        try {
            BitSet.valueOf((byte[]) null);
        } catch (NullPointerException ex) {
            System.out.println("valueOf((byte[]) null) -> " + ex.getClass().getName());
        }
        }
        section("valueOf-long");
        {
        long[] longs = new long[] {0b101L, 0b11L};
        BitSet fromLongs = BitSet.valueOf(longs);
        System.out.println("valueOf(long[]{5, 3}) -> " + fromLongs + "（第 1 个 long 的 bit0、bit1 即下标 64、65）");
        System.out.println("get(0)=" + fromLongs.get(0) + "，get(2)=" + fromLongs.get(2) + "，get(64)=" + fromLongs.get(64) + "，get(65)=" + fromLongs.get(65));
        System.out.println("空数组 valueOf -> " + BitSet.valueOf(new long[0]) + "，isEmpty=" + BitSet.valueOf(new long[0]).isEmpty());
        System.out.println("末尾 0 long 被忽略 -> " + BitSet.valueOf(new long[] {1L, 0L}));
        System.out.println("和 toLongArray 往返 -> " + Arrays.equals(new long[] {5L, 3L}, fromLongs.toLongArray()));
        try {
            BitSet.valueOf((long[]) null);
        } catch (NullPointerException ex) {
            System.out.println("valueOf((long[]) null) -> " + ex.getClass().getName());
        }
        }
        section("valueOf-ByteBuffer");
        {
        ByteBuffer bb = ByteBuffer.wrap(new byte[] {0x05, 0x02});
        BitSet fromBb = BitSet.valueOf(bb);
        System.out.println("position=0 的 ByteBuffer -> " + fromBb);
        System.out.println("调用后 buffer 的 position/limit 不变 -> " + bb.position() + "/" + bb.limit());
        ByteBuffer sliced = ByteBuffer.wrap(new byte[] {0x05, 0x02});
        sliced.position(1);
        System.out.println("position=1 只读 [position, limit) -> " + BitSet.valueOf(sliced) + "（0x02 的 bit1 成为下标 1）");
        System.out.println("position 仍为 -> " + sliced.position());
        ByteBuffer mutable = ByteBuffer.wrap(new byte[] {0x01});
        BitSet snapshot = BitSet.valueOf(mutable);
        mutable.put(0, (byte) 0x00);
        System.out.println("之后修改 buffer 不影响已构造的 BitSet -> " + snapshot);
        try {
            BitSet.valueOf((ByteBuffer) null);
        } catch (NullPointerException ex) {
            System.out.println("valueOf((ByteBuffer) null) -> " + ex.getClass().getName());
        }
        }
        section("valueOf-LongBuffer");
        {
        LongBuffer lb = LongBuffer.wrap(new long[] {5L, 2L});
        BitSet fromLb = BitSet.valueOf(lb);
        System.out.println("position=0 的 LongBuffer -> " + fromLb + "（5 的 bit0、bit2，2 的 bit1 即下标 65）");
        System.out.println("调用后 buffer 的 position/limit 不变 -> " + lb.position() + "/" + lb.limit());
        LongBuffer sliced = LongBuffer.wrap(new long[] {7L, 6L});
        sliced.position(1);
        System.out.println("position=1 只读 [position, limit) -> " + BitSet.valueOf(sliced) + "（6 的 bit1、bit2 成为下标 1、2）");
        System.out.println("position 仍为 -> " + sliced.position());
        try {
            BitSet.valueOf((LongBuffer) null);
        } catch (NullPointerException ex) {
            System.out.println("valueOf((LongBuffer) null) -> " + ex.getClass().getName());
        }
        }
        section("xor-basic");
        {
        BitSet a = of(0, 1, 2, 3);
        BitSet b = of(1, 3, 4);
        a.xor(b);
        System.out.println("{0,1,2,3} xor {1,3,4} -> " + a + "（只在一方出现的位保留）");
        System.out.println("参数 b 未被修改 -> " + b);
        BitSet self = of(0, 5, 60);
        self.xor(self);
        System.out.println("和自己 xor -> " + self + "，isEmpty=" + self.isEmpty());
        BitSet unchanged = of(2, 7);
        unchanged.xor(new BitSet());
        System.out.println("和空 BitSet xor 不变 -> " + unchanged);
        BitSet longer = of(0);
        longer.xor(of(0, 1, 100));
        System.out.println("{0} xor {0,1,100} -> " + longer);
        }
        section("xor-null");
        {
        BitSet bs = of(1, 2);
        try {
            bs.xor(null);
        } catch (NullPointerException ex) {
            System.out.println("xor(null) -> " + ex.getClass().getName());
        }
        System.out.println("出错后原 BitSet 不变 -> " + bs);
        }
    }
}
