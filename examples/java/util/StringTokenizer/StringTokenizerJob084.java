import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public class StringTokenizerJob084 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-default");
        StringTokenizer st = new StringTokenizer("this is a test");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }

        section("constructors-delim");
        StringTokenizer csv = new StringTokenizer("a,b,,c", ",");
        System.out.println("count=" + csv.countTokens());
        while (csv.hasMoreTokens()) {
            System.out.println("token=[" + csv.nextToken() + "]");
        }

        section("constructors-returnDelims");
        StringTokenizer keep = new StringTokenizer("a,b", ",", true);
        StringBuilder kept = new StringBuilder();
        while (keep.hasMoreTokens()) {
            kept.append("[").append(keep.nextToken()).append("]");
        }
        System.out.println("returnDelims=true -> " + kept);
        StringTokenizer skip = new StringTokenizer("a,b", ",", false);
        StringBuilder skipped = new StringBuilder();
        while (skip.hasMoreTokens()) {
            skipped.append("[").append(skip.nextToken()).append("]");
        }
        System.out.println("returnDelims=false -> " + skipped);

        section("constructors-null");
        try {
            new StringTokenizer(null);
        } catch (NullPointerException e) {
            System.out.println("str 为 null 构造时 -> " + e.getClass().getSimpleName());
        }
        StringTokenizer nullDelim = new StringTokenizer("a b", null);
        System.out.println("delim 为 null 构造成功");
        try {
            nullDelim.hasMoreTokens();
        } catch (NullPointerException e) {
            System.out.println("之后调用 hasMoreTokens -> " + e.getClass().getSimpleName());
        }

        section("countTokens-basic");
        StringTokenizer counter = new StringTokenizer("one two three");
        System.out.println("初始 countTokens=" + counter.countTokens());
        System.out.println("nextToken=" + counter.nextToken());
        System.out.println("读取一个后 countTokens=" + counter.countTokens());
        System.out.println("再读一个=" + counter.nextToken() + "，剩余=" + counter.countTokens());

        section("hasMoreElements-basic");
        StringTokenizer elems = new StringTokenizer("red green");
        System.out.println("初始 hasMoreElements=" + elems.hasMoreElements() + "，hasMoreTokens=" + elems.hasMoreTokens());
        System.out.println("取出=" + elems.nextElement());
        System.out.println("还剩=" + elems.hasMoreElements());
        elems.nextElement();
        System.out.println("取完后 hasMoreElements=" + elems.hasMoreElements());

        section("hasMoreTokens-basic");
        StringTokenizer hm = new StringTokenizer("   ");
        System.out.println("只有分隔符: " + hm.hasMoreTokens());
        StringTokenizer hm2 = new StringTokenizer("a");
        System.out.println("有内容: " + hm2.hasMoreTokens());
        hm2.nextToken();
        System.out.println("取完之后: " + hm2.hasMoreTokens());

        section("nextElement-basic");
        StringTokenizer ne = new StringTokenizer("x y");
        Object first = ne.nextElement();
        System.out.println("first=" + first + "，类型 String: " + (first instanceof String));
        ne.nextElement();
        try {
            ne.nextElement();
        } catch (NoSuchElementException e) {
            System.out.println("越界 -> " + e.getClass().getSimpleName());
        }

        section("nextToken-basic");
        StringTokenizer nt = new StringTokenizer("alpha beta");
        System.out.println(nt.nextToken());
        System.out.println(nt.nextToken());
        try {
            nt.nextToken();
        } catch (NoSuchElementException e) {
            System.out.println("无更多 token -> " + e.getClass().getSimpleName());
        }

        section("nextToken-delim");
        StringTokenizer sw = new StringTokenizer("a,b;c,d", ",");
        System.out.println("默认分隔符: " + sw.nextToken());
        System.out.println("切换为分号: " + sw.nextToken(";"));
        System.out.println("新分隔符保持: " + sw.nextToken());
        try {
            new StringTokenizer("a,b", ",").nextToken(null);
        } catch (NullPointerException e) {
            System.out.println("nextToken(null) -> " + e.getClass().getSimpleName());
        }
        StringTokenizer exhausted = new StringTokenizer("a,b", ",");
        exhausted.nextToken();
        exhausted.nextToken();
        try {
            exhausted.nextToken();
        } catch (NoSuchElementException e) {
            System.out.println("已耗尽 -> " + e.getClass().getSimpleName());
        }

        section("class-basic");
        StringTokenizer legacy = new StringTokenizer("this is a test");
        StringBuilder tokens = new StringBuilder();
        while (legacy.hasMoreTokens()) {
            tokens.append("[").append(legacy.nextToken()).append("]");
        }
        System.out.println("StringTokenizer -> " + tokens);
        String[] parts = "this is a test".split("\\s");
        System.out.println("split 结果长度=" + parts.length + "，第一项=" + parts[0]);
    }
}
