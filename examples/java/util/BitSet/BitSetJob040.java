import java.util.Arrays;
import java.util.BitSet;

public class BitSetJob040 {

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

    static String hex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(String.format("%02x", bytes[i] & 0xff));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        section("class-overview");
        BitSet overview = new BitSet();
        overview.set(1);
        overview.set(3);
        overview.set(5);
        System.out.println("直接构造并置位 -> " + overview + "，cardinality=" + overview.cardinality()
                + "，length=" + overview.length() + "，size=" + overview.size());
        BitSet other = new BitSet();
        other.set(3);
        other.set(4);
        overview.and(other);
        System.out.println("与 {3,4} 做 AND -> " + overview);
        overview.flip(0);
        System.out.println("再 flip(0) -> " + overview);
        overview.clear();
        System.out.println("clear() 后 isEmpty=" + overview.isEmpty());

        section("constructors-basic");
        BitSet empty = new BitSet();
        System.out.println("new BitSet(): isEmpty=" + empty.isEmpty() + "，size=" + empty.size() + "，get(0)=" + empty.get(0));
        BitSet sized = new BitSet(100);
        System.out.println("new BitSet(100): size=" + sized.size() + "，get(99)=" + sized.get(99));
        BitSet zero = new BitSet(0);
        System.out.println("new BitSet(0): size=" + zero.size() + "，isEmpty=" + zero.isEmpty());
        zero.set(0);
        System.out.println("new BitSet(0) 之后 set(0): " + zero);
        try {
            new BitSet(-1);
        } catch (NegativeArraySizeException e) {
            System.out.println("new BitSet(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("and-basic");
        BitSet andA = of(0, 1, 2, 3);
        andA.and(of(1, 2, 3, 4));
        System.out.println("{0,1,2,3} and {1,2,3,4} -> " + andA);
        BitSet andDisjoint = of(0, 2);
        andDisjoint.and(of(1, 3));
        System.out.println("{0,2} and {1,3} -> " + andDisjoint + "，isEmpty=" + andDisjoint.isEmpty());
        BitSet andSelf = of(0, 5);
        andSelf.and(andSelf);
        System.out.println("和自己 AND 不变 -> " + andSelf);

        section("andNot-basic");
        BitSet mask = of(0, 1, 2, 3);
        mask.andNot(of(1, 3));
        System.out.println("{0,1,2,3} andNot {1,3} -> " + mask);
        BitSet clearAll = of(0, 1, 2);
        clearAll.andNot(clearAll);
        System.out.println("自己 andNot 自己 -> " + clearAll);

        section("cardinality-basic");
        System.out.println("空 BitSet cardinality -> " + new BitSet().cardinality());
        BitSet card = of(0, 2, 5, 63);
        System.out.println("{0,2,5,63} cardinality -> " + card.cardinality());
        card.clear(2);
        System.out.println("clear(2) 之后 cardinality -> " + card.cardinality());

        section("clear-basic");
        BitSet c1 = of(0, 1, 2, 5);
        c1.clear(1);
        System.out.println("clear(1) -> " + c1);
        c1.clear(1);
        System.out.println("再次 clear(1) 不变 -> " + c1);
        c1.clear(2, 6);
        System.out.println("clear(2, 6) -> " + c1);
        c1.set(100);
        c1.clear(50, 200);
        System.out.println("clear(50, 200) 越过末尾 -> " + c1);
        c1.clear();
        System.out.println("clear() -> " + c1 + "，isEmpty=" + c1.isEmpty() + "，size=" + c1.size());

        section("clear-exceptions");
        BitSet cEx = of(0, 1, 2);
        try {
            cEx.clear(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("clear(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            cEx.clear(3, 1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("clear(3, 1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            cEx.clear(1, -2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("clear(1, -2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("clone-basic");
        BitSet original = of(0, 3, 9);
        BitSet copy = (BitSet) original.clone();
        System.out.println("clone 后 equals=" + original.equals(copy) + "，同一个对象=" + (original == copy));
        copy.set(20);
        System.out.println("改副本后 副本=" + copy);
        System.out.println("原对象不受影响 原对象=" + original);

        section("equals-basic");
        BitSet eqA = new BitSet();
        eqA.set(3);
        BitSet eqB = new BitSet(500);
        eqB.set(3);
        System.out.println("容量不同、置位相同 -> " + eqA.equals(eqB));
        eqB.set(4);
        System.out.println("多置一位 -> " + eqA.equals(eqB));
        System.out.println("和 null 比 -> " + eqA.equals(null));
        System.out.println("和非 BitSet 比 -> " + eqA.equals("{3}"));

        section("flip-basic");
        BitSet flip = of(0, 2);
        flip.flip(0);
        System.out.println("{0,2} flip(0) -> " + flip);
        flip.flip(3);
        System.out.println("再 flip(3)（原本未设置）-> " + flip);
        BitSet rangeFlip = of(0, 1, 5);
        rangeFlip.flip(1, 4);
        System.out.println("{0,1,5} flip(1, 4) -> " + rangeFlip);
        rangeFlip.flip(2, 2);
        System.out.println("flip(2, 2) 空区间不变 -> " + rangeFlip);

        section("flip-exceptions");
        BitSet flipEx = of(0);
        try {
            flipEx.flip(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("flip(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            flipEx.flip(4, 2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("flip(4, 2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("get-basic");
        BitSet get = of(0, 2, 5);
        System.out.println("{0,2,5} get(2) -> " + get.get(2));
        System.out.println("{0,2,5} get(3) -> " + get.get(3));
        System.out.println("超出当前长度的 get(100) -> " + get.get(100));
        try {
            get.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("get-range");
        BitSet src = of(0, 1, 2, 5);
        BitSet slice = src.get(1, 4);
        System.out.println("{0,1,2,5} get(1, 4) -> " + slice + "（原 bit1、bit2 落到结果的 bit0、bit1）");
        System.out.println("原对象不变 -> " + src + "，新对象=" + (slice != src));
        System.out.println("get(10, 20) -> " + src.get(10, 20) + "，isEmpty=" + src.get(10, 20).isEmpty());
        System.out.println("get(4, 100) toIndex 截断到 length -> " + src.get(4, 100));
        try {
            src.get(4, 2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(4, 2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("hashCode-basic");
        BitSet h1 = new BitSet();
        h1.set(0);
        h1.set(5);
        BitSet h2 = new BitSet(1024);
        h2.set(5);
        h2.set(0);
        System.out.println("空 BitSet 的 hashCode -> " + new BitSet().hashCode());
        System.out.println("置位相同、容量不同 hashCode 相同 -> " + (h1.hashCode() == h2.hashCode()));
        int before = h1.hashCode();
        h1.set(6);
        System.out.println("置位改变后 hashCode 改变 -> " + (before != h1.hashCode()));

        section("intersects-basic");
        System.out.println("{0,2} 与 {1,2} 相交 -> " + of(0, 2).intersects(of(1, 2)));
        System.out.println("{0,2} 与 {1,3} 相交 -> " + of(0, 2).intersects(of(1, 3)));
        System.out.println("空 BitSet 与任何集合相交 -> " + new BitSet().intersects(of(0)));
        System.out.println("和自己相交 -> " + of(7).intersects(of(7)));

        section("isEmpty-basic");
        BitSet isE = new BitSet();
        System.out.println("新建 -> " + isE.isEmpty());
        isE.set(100);
        System.out.println("set(100) 后 -> " + isE.isEmpty());
        isE.clear(100);
        System.out.println("clear(100) 后 -> " + isE.isEmpty());
        isE.set(3);
        isE.clear();
        System.out.println("clear() 后 -> " + isE.isEmpty());

        section("length-basic");
        System.out.println("空 BitSet length -> " + new BitSet().length());
        BitSet len = of(0, 5, 9);
        System.out.println("{0,5,9} length -> " + len.length() + "，size -> " + len.size());
        len.clear(9);
        System.out.println("clear(9) 后 length -> " + len.length());
        len.clear();
        System.out.println("clear() 后 length -> " + len.length());

        section("nextClearBit-basic");
        BitSet nc = of(0, 1, 2, 5);
        System.out.println("{0,1,2,5} nextClearBit(0) -> " + nc.nextClearBit(0));
        System.out.println("nextClearBit(3) -> " + nc.nextClearBit(3));
        System.out.println("nextClearBit(5) -> " + nc.nextClearBit(5));
        System.out.println("空 BitSet nextClearBit(7) -> " + new BitSet().nextClearBit(7));
        try {
            nc.nextClearBit(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("nextClearBit(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("nextSetBit-basic");
        BitSet ns = of(0, 1, 2, 5);
        System.out.println("{0,1,2,5} nextSetBit(0) -> " + ns.nextSetBit(0));
        System.out.println("nextSetBit(1) -> " + ns.nextSetBit(1));
        System.out.println("nextSetBit(3) -> " + ns.nextSetBit(3));
        System.out.println("nextSetBit(6) -> " + ns.nextSetBit(6));
        System.out.println("空 BitSet nextSetBit(0) -> " + new BitSet().nextSetBit(0));
        try {
            ns.nextSetBit(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("nextSetBit(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("nextSetBit-iterate");
        BitSet iter = of(1, 4, 9);
        StringBuilder visited = new StringBuilder();
        for (int i = iter.nextSetBit(0); i >= 0; i = iter.nextSetBit(i + 1)) {
            if (visited.length() > 0) {
                visited.append(", ");
            }
            visited.append(i);
        }
        System.out.println("遍历置位下标 -> " + visited);

        section("or-basic");
        BitSet orA = of(0, 2);
        orA.or(of(1, 2));
        System.out.println("{0,2} or {1,2} -> " + orA);
        BitSet orEmpty = of(3);
        orEmpty.or(new BitSet());
        System.out.println("{3} or 空 -> " + orEmpty);
        BitSet orSelf = of(0, 7);
        orSelf.or(orSelf);
        System.out.println("和自己 OR 不变 -> " + orSelf);

        section("previousClearBit-basic");
        BitSet pc = of(0, 1, 2, 5);
        System.out.println("{0,1,2,5} previousClearBit(5) -> " + pc.previousClearBit(5));
        System.out.println("previousClearBit(9) -> " + pc.previousClearBit(9));
        System.out.println("previousClearBit(2) 前面没有 0 -> " + pc.previousClearBit(2));
        System.out.println("previousClearBit(-1) -> " + pc.previousClearBit(-1));
        try {
            pc.previousClearBit(-2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("previousClearBit(-2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("previousSetBit-basic");
        BitSet ps = of(0, 1, 2, 5);
        System.out.println("{0,1,2,5} previousSetBit(5) -> " + ps.previousSetBit(5));
        System.out.println("previousSetBit(4) -> " + ps.previousSetBit(4));
        System.out.println("previousSetBit(100) -> " + ps.previousSetBit(100));
        System.out.println("previousSetBit(0) -> " + ps.previousSetBit(0));
        System.out.println("previousSetBit(-1) -> " + ps.previousSetBit(-1));
        try {
            ps.previousSetBit(-2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("previousSetBit(-2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("set-basic");
        BitSet set = new BitSet();
        set.set(3);
        System.out.println("set(3) -> " + set);
        set.set(3, false);
        System.out.println("set(3, false) -> " + set);
        set.set(5, true);
        System.out.println("set(5, true) -> " + set);
        set.set(1, 4);
        System.out.println("set(1, 4) -> " + set);
        set.set(0, 6, false);
        System.out.println("set(0, 6, false) -> " + set);
        set.set(2, 2);
        System.out.println("set(2, 2) 空区间不变 -> " + set);

        section("set-exceptions");
        BitSet setEx = new BitSet();
        try {
            setEx.set(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            setEx.set(3, 1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(3, 1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            setEx.set(1, -2, true);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(1, -2, true) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("size-basic");
        BitSet sz = new BitSet();
        System.out.println("new BitSet() size -> " + sz.size());
        System.out.println("new BitSet(100) size -> " + new BitSet(100).size());
        sz.set(200);
        System.out.println("set(200) 后 size -> " + sz.size() + "，length -> " + sz.length());
        sz.clear();
        System.out.println("clear() 后 size -> " + sz.size() + "，length -> " + sz.length());

        section("stream-basic");
        BitSet st = of(0, 2, 5);
        System.out.println("{0,2,5} stream().toArray() -> " + Arrays.toString(st.stream().toArray()));
        System.out.println("stream().count() -> " + st.stream().count() + "，cardinality() -> " + st.cardinality());
        System.out.println("stream().sum() -> " + st.stream().sum());
        System.out.println("空 BitSet stream().count() -> " + new BitSet().stream().count());

        section("toByteArray-basic");
        BitSet bytes = of(0, 1, 7, 8);
        byte[] arr = bytes.toByteArray();
        System.out.println("{0,1,7,8} toByteArray() 长度 -> " + arr.length + "，字节 -> " + hex(arr));
        System.out.println("bit0 对应第 0 字节 bit0 -> " + ((arr[0] & (1 << (0 % 8))) != 0));
        System.out.println("bit8 对应第 1 字节 bit0 -> " + ((arr[1] & (1 << (8 % 8))) != 0));
        System.out.println("空 BitSet toByteArray() 长度 -> " + new BitSet().toByteArray().length);
        System.out.println("只置 bit8 -> 长度 " + of(8).toByteArray().length + "，字节 -> " + hex(of(8).toByteArray()));
    }
}
