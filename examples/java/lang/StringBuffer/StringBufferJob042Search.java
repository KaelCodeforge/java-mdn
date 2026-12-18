public class StringBufferJob042Search {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("codePointAt-basic");
        {
        StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        System.out.println("length -> " + sb.length());
        System.out.println("codePointAt(0) -> " + sb.codePointAt(0));
        System.out.println("codePointAt(1) -> " + Integer.toHexString(sb.codePointAt(1)).toUpperCase()
                + "（" + sb.codePointAt(1) + "）");
        System.out.println("codePointAt(2) -> 低代理 " + Integer.toHexString(sb.codePointAt(2)).toUpperCase());
        System.out.println("codePointAt(3) -> " + sb.codePointAt(3));

        }
        section("codePointAt-bounds");
        {
        StringBuffer sb = new StringBuffer("hi");
        try {
            sb.codePointAt(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("负下标 -> " + ex.getClass().getName());
        }
        try {
            sb.codePointAt(2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index == length -> " + ex.getClass().getSimpleName());
        }

        }
        section("codePointBefore-basic");
        {
        StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        System.out.println("codePointBefore(1) -> " + sb.codePointBefore(1));
        System.out.println("codePointBefore(2) -> 高代理 " + Integer.toHexString(sb.codePointBefore(2)).toUpperCase());
        System.out.println("codePointBefore(3) -> " + Integer.toHexString(sb.codePointBefore(3)).toUpperCase());
        System.out.println("codePointBefore(4) -> " + sb.codePointBefore(4));

        }
        section("codePointBefore-bounds");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.codePointBefore(0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index == 0 -> " + ex.getClass().getName());
        }
        try {
            sb.codePointBefore(4);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index > length -> " + ex.getClass().getSimpleName());
        }

        }
        section("codePointCount-basic");
        {
        StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        System.out.println("length -> " + sb.length());
        System.out.println("codePointCount(0, length) -> " + sb.codePointCount(0, sb.length()));
        System.out.println("codePointCount(0, 1) -> " + sb.codePointCount(0, 1));
        System.out.println("codePointCount(1, 3) -> " + sb.codePointCount(1, 3));
        System.out.println("codePointCount(0, 3) -> " + sb.codePointCount(0, 3));
        System.out.println("空区间 -> " + sb.codePointCount(2, 2));

        }
        section("codePointCount-unpaired");
        {
        StringBuffer unpaired = new StringBuffer("A").append('\uDE00').append("B");
        System.out.println("length -> " + unpaired.length());
        System.out.println("codePointCount(0, length) -> " + unpaired.codePointCount(0, unpaired.length()));

        }
        section("codePointCount-invalid");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.codePointCount(-1, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("beginIndex < 0 -> " + ex.getClass().getName());
        }
        try {
            sb.codePointCount(2, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("beginIndex > endIndex -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.codePointCount(0, 4);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("endIndex > length -> " + ex.getClass().getSimpleName());
        }

        }
        section("offsetByCodePoints-basic");
        {
        StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        System.out.println("length -> " + sb.length());
        System.out.println("offsetByCodePoints(0, 1) -> " + sb.offsetByCodePoints(0, 1));
        System.out.println("offsetByCodePoints(0, 2) -> " + sb.offsetByCodePoints(0, 2));
        System.out.println("offsetByCodePoints(0, 3) -> " + sb.offsetByCodePoints(0, 3));
        System.out.println("从 3 回退 1 个码点 -> " + sb.offsetByCodePoints(3, -1));
        System.out.println("从末尾回退 3 个码点 -> " + sb.offsetByCodePoints(4, -3));
        System.out.println("偏移 0 原样返回 -> " + sb.offsetByCodePoints(1, 0));

        }
        section("offsetByCodePoints-invalid");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.offsetByCodePoints(-1, 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index < 0 -> " + ex.getClass().getName());
        }
        try {
            sb.offsetByCodePoints(4, 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index > length -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.offsetByCodePoints(0, 4);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("向前超出 -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.offsetByCodePoints(3, -4);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("向后超出 -> " + ex.getClass().getSimpleName());
        }

        }
    }
}
